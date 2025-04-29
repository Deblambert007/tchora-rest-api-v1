package me.deblambert.tchorarestapiv1.features.auth.services;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.deblambert.tchorarestapiv1.common.exceptions.errors.EntityAlreadyExistsException;
import me.deblambert.tchorarestapiv1.common.types.RoleType;
import me.deblambert.tchorarestapiv1.common.utils.auth.AuthUtils;
import me.deblambert.tchorarestapiv1.common.utils.mail.MailUtils;
import me.deblambert.tchorarestapiv1.common.utils.otp.OtpUtils;
import me.deblambert.tchorarestapiv1.features.auth.dto.mapper.RegisterMapper;
import me.deblambert.tchorarestapiv1.features.auth.dto.requests.*;
import me.deblambert.tchorarestapiv1.features.auth.dto.responses.ConfirmOtpResponse;
import me.deblambert.tchorarestapiv1.features.auth.dto.responses.LoginResponse;
import me.deblambert.tchorarestapiv1.features.auth.dto.responses.RegisterResponse;
import me.deblambert.tchorarestapiv1.features.auth.dto.responses.ResetPasswordRequest;
import me.deblambert.tchorarestapiv1.features.geography.address.entities.AddressEntity;
import me.deblambert.tchorarestapiv1.features.geography.address.repository.AddressRepository;
import me.deblambert.tchorarestapiv1.features.geography.cities.repository.CityRepository;
import me.deblambert.tchorarestapiv1.features.geography.country.repository.CountryRepository;
import me.deblambert.tchorarestapiv1.features.profile.entities.ProfileEntity;
import me.deblambert.tchorarestapiv1.features.role.repository.RoleRepository;
import me.deblambert.tchorarestapiv1.features.user.entities.UserEntity;
import me.deblambert.tchorarestapiv1.features.user.repository.UserRepository;
import me.deblambert.tchorarestapiv1.features.workspace.entities.WorkspaceEntity;
import me.deblambert.tchorarestapiv1.features.workspace.repository.WorkspaceRepository;
import me.deblambert.tchorarestapiv1.security.auth.entity.CustomUserDetails;
import me.deblambert.tchorarestapiv1.security.auth.services.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final CityRepository cityRepository;
    private final CountryRepository countryRepository;
    private final WorkspaceRepository workspaceRepository;
    private final RoleRepository roleRepository;
    private final AddressRepository addressRepository;
    private final RegisterMapper registerMapper;
    private final MailUtils mailUtils;
    private final OtpUtils otpUtils;

    public LoginResponse login(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.email(), loginRequest.password()));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        final String token = this.jwtService.generateToken(userDetails);
        return new LoginResponse("Login successfully.", token);
    }

    @Transactional
    public RegisterResponse register(RegisterRequest registerRequest) {
        Integer otp = this.otpUtils.generateOtp();

        this.validateUniqueCredentials(registerRequest.email(), registerRequest.username());

        var country = this.countryRepository.findById(registerRequest.countryId())
                .orElseThrow(() -> new EntityNotFoundException("Country does not exist!"));
        var city = this.cityRepository.findById(registerRequest.cityId())
                .orElseThrow(() -> new EntityNotFoundException("City does not exist!"));
        var role = this.roleRepository.findByName(RoleType.OWNER)
                .orElseThrow(() -> new EntityNotFoundException("Role does not exist!"));

        AddressEntity address = new AddressEntity();
        address.setStreet(registerRequest.street());
        address.setPostalCode(registerRequest.codePostal());
        address.setCountry(country);
        address.setCity(city);
        this.addressRepository.save(address);

        ProfileEntity profile = new ProfileEntity();
        profile.setFirstName(registerRequest.firstName());
        profile.setLastName(registerRequest.lastName());
        profile.setAddress(address);

        UserEntity user = new UserEntity();
        user.setUsername(registerRequest.username());
        user.setEmail(registerRequest.email());
        user.setPassword(passwordEncoder.encode(registerRequest.password()));
        user.setOtp(otp);
        user.setOtpExpiration(LocalDateTime.now().plusMinutes(8));
        user.setVerified(false);
        user.setProfile(profile);
        user.setRoles(Set.of(role));

        WorkspaceEntity workspace = new WorkspaceEntity();
        workspace.setName("My Workspace");
        workspace.setDescription("Your personal space to manage projects and collaborate.");
        workspace.setOwner(user);
        user.setWorkspaces(Set.of(workspace));

        this.userRepository.save(user);
        this.workspaceRepository.save(workspace);

        this.mailUtils.sendOtpConfirmation(user.getEmail(), user.getUsername(), user.getOtp());

        return this.registerMapper.toDto(user);

    }

    @Transactional
    public ConfirmOtpResponse confirmOtp(ConfirmOtpRequest request) {
        UserEntity user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        if (user.getOtp() == null || user.getOtpExpiration() == null) {
            throw new EntityAlreadyExistsException("No OTP pending for this user");
        }

        if (user.getOtpExpiration().isBefore(LocalDateTime.now())) {
            throw new BadCredentialsException("OTP has expired. Please request a new one.");
        }

        if (!user.getOtp().equals(request.otp())) {
            throw new EntityNotFoundException("Invalid OTP");
        }

        user.setVerified(true);
        user.setOtp(null);
        user.setOtpExpiration(null);
        userRepository.save(user);

        return new ConfirmOtpResponse(
                "Your account has been successfully verified.",
                this.registerMapper.toDto(user)
        );
    }

    @Transactional
    public RegisterResponse getCurrentUser() {
        UserEntity user = AuthUtils.getCurrentUser();
        return registerMapper.toDto(user);
    }

    @Transactional
    public Map<String, String> resendOtp(ResendOtpRequest request) {
        UserEntity user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        if (user.getOtpExpiration() != null && user.getOtpExpiration().isAfter(LocalDateTime.now())) {
            throw new EntityAlreadyExistsException("An OTP has already been sent and is still valid.");
        }

        Integer newOtp = otpUtils.generateOtp();
        user.setOtp(newOtp);
        user.setOtpExpiration(LocalDateTime.now().plusMinutes(8));
        userRepository.save(user);

        mailUtils.sendOtpConfirmation(user.getEmail(), user.getUsername(), newOtp);

        return Map.of("message", "Please check your inbox. A new verification code has been sent.");
    }

    @Transactional
    public Map<String, String> forgotPassword(ForgotPasswordRequest request) {
        UserEntity user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        Integer otp = otpUtils.generateOtp();
        user.setOtp(otp);
        user.setOtpExpiration(LocalDateTime.now().plusMinutes(8));
        userRepository.save(user);

        mailUtils.sendOtpResetPassword(user.getEmail(), user.getUsername(), otp);

        return Map.of("message", "Please check your inbox.");
    }

    @Transactional
    public Map<String, String> resetPassword(ResetPasswordRequest request) {
        UserEntity user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        if (user.getOtp() == null || user.getOtpExpiration() == null ||
                user.getOtpExpiration().isBefore(LocalDateTime.now()) ||
                !user.getOtp().equals(request.otp())) {
            throw new BadCredentialsException("Invalid or expired OTP.");
        }

        user.setPassword(passwordEncoder.encode(request.newPassword()));
        user.setOtp(null);
        user.setOtpExpiration(null);
        userRepository.save(user);

        return Map.of("message", "Your account has been successfully reset.");
    }

    private void validateUniqueCredentials(String email, String username) {
        if (this.userRepository.findByEmail(email).isPresent()) {
            throw new EntityAlreadyExistsException("Email already exists!");
        }

        if (this.userRepository.findByUsername(username).isPresent()) {
            throw new EntityAlreadyExistsException("Username already exists!");
        }
    }


}

package me.deblambert.tchora.features.auth.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import me.deblambert.tchora.common.exceptions.errors.entities.EntityAlreadyExistsException;
import me.deblambert.tchora.common.exceptions.errors.entities.OtpStillValidException;
import me.deblambert.tchora.common.utils.mail.MailUtils;
import me.deblambert.tchora.common.utils.otp.OtpUtils;
import me.deblambert.tchora.features.auth.dto.requests.*;
import me.deblambert.tchora.features.auth.dto.responses.ConfirmOtpResponse;
import me.deblambert.tchora.features.auth.dto.responses.ConnectUserResponse;
import me.deblambert.tchora.features.auth.dto.responses.CreateUserResponse;
import me.deblambert.tchora.features.geography.address.entities.AddressEntity;
import me.deblambert.tchora.features.geography.address.repository.AddressRepository;
import me.deblambert.tchora.features.geography.city.repository.CityRepository;
import me.deblambert.tchora.features.geography.country.repository.CountryRepository;
import me.deblambert.tchora.features.profile.entities.ProfileEntity;
import me.deblambert.tchora.features.role.repository.RoleRepository;
import me.deblambert.tchora.features.role.type.RoleType;
import me.deblambert.tchora.features.user.dto.responses.UserResponse;
import me.deblambert.tchora.features.user.entities.UserEntity;
import me.deblambert.tchora.features.user.mapper.UserMapper;
import me.deblambert.tchora.features.user.repository.UserRepository;
import me.deblambert.tchora.features.workspace.entities.WorkspaceEntity;
import me.deblambert.tchora.features.workspace.repositories.WorkspaceRepository;
import me.deblambert.tchora.config.security.auth.entities.CustomUserDetail;
import me.deblambert.tchora.config.security.auth.utils.JwtUtils;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final CountryRepository countryRepository;
    private final CityRepository cityRepository;
    private final AddressRepository addressRepository;
    private final OtpUtils otpUtils;
    private final UserRepository userRepository;
    private final WorkspaceRepository workspaceRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final MailUtils mailUtils;
    private final RoleRepository roleRepository;


    public ConnectUserResponse login(ConnectUserRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        Object principal = authentication.getPrincipal();
        if (!(principal instanceof CustomUserDetail userDetails)) {
            throw new UsernameNotFoundException("Authentication principal is not of expected type.");
        }

        if (!userDetails.isEnabled()) {
            throw new OtpStillValidException("Account not verified. Please confirm your email before logging in.");
        }

        String token = jwtUtils.generateToken(userDetails);
        return new ConnectUserResponse("You are now logged in", token);
    }


    @Transactional
    public CreateUserResponse register(Long countryId, Long cityId, CreateUserRequest createUserRequest) {

        this.validateUniqueCredentials(createUserRequest.email(), createUserRequest.username());

        var country = this.countryRepository.findById(countryId)
                .orElseThrow(() -> new EntityNotFoundException("Country does not exist!"));

        var city = this.cityRepository.findById(cityId)
                .orElseThrow(() -> new EntityNotFoundException("City does not exist!"));

        var role = this.roleRepository.findByName(RoleType.OWNER)
                .orElseThrow(() -> new EntityNotFoundException("Role OWNER does not exist!"));

        AddressEntity address = new AddressEntity();
        address.setCountry(country);
        address.setCity(city);
        this.addressRepository.save(address);

        ProfileEntity profile = new ProfileEntity();
        profile.setFirstName(createUserRequest.firstName());
        profile.setLastName(createUserRequest.lastName());
        profile.setAddress(address);

        UserEntity user = new UserEntity();
        user.setUsername(createUserRequest.username());
        user.setEmail(createUserRequest.email());
        user.setPassword(passwordEncoder.encode(createUserRequest.password()));
        user.setOtp(otpUtils.generateOtp());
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

        UserEntity savedUser = this.userRepository.findByEmail(user.getEmail()).orElseThrow();
        UserResponse response = this.userMapper.toDto(savedUser);

        this.mailUtils.sendOtpConfirmation(user.getEmail(), user.getUsername(), user.getOtp());

        return new CreateUserResponse("Account created. Please check your email to confirm.", response);
    }


    @Transactional
    public ConfirmOtpResponse confirmOtp(ConfirmOtpRequest request) {
        var user = this.userRepository.findByEmail(request.email())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        this.validateOtp(user, request.otp());

        user.setVerified(true);
        user.setOtp(null);
        user.setOtpExpiration(null);
        this.userRepository.save(user);

        return new ConfirmOtpResponse(
                "Account verified successfully. You can now log in.",
                this.userMapper.toDto(user)
        );
    }

    @Transactional
    public Map<String, String> resendOtp(ResendOtpRequest request) {
        UserEntity user = this.userRepository.findByEmail(request.email())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        if (user.getOtpExpiration() != null && user.getOtpExpiration().isAfter(LocalDateTime.now())) {
            throw new OtpStillValidException("An OTP has already been sent and is still valid.");
        }

        Integer newOtp = this.otpUtils.generateOtp();
        user.setOtp(newOtp);
        user.setOtpExpiration(LocalDateTime.now().plusMinutes(8));

        this.userRepository.save(user);

        this.mailUtils.sendOtpConfirmation(user.getEmail(), user.getUsername(), newOtp);

        return Map.of("message", "Please check your inbox. A new verification code has been sent.");
    }

    @Transactional
    public Map<String, String> forgotPassword(ForgotPasswordRequest request) {
        UserEntity user = this.userRepository.findByEmail(request.email())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        Integer otp = this.otpUtils.generateOtp();
        user.setOtp(otp);
        user.setOtpExpiration(LocalDateTime.now().plusMinutes(8));

        this.userRepository.save(user);
        this.mailUtils.sendOtpResetPassword(user.getEmail(), user.getUsername(), otp);

        return Map.of("message", "Please check your inbox.");
    }

    @Transactional
    public Map<String, String> resetPassword(ResetPasswordRequest request) {
        UserEntity user = this.userRepository.findByEmail(request.email())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        this.validateOtp(user, request.otp());

        user.setPassword(passwordEncoder.encode(request.newPassword()));
        user.setOtp(null);
        user.setOtpExpiration(null);

        this.userRepository.save(user);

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

    private void validateOtp(UserEntity user, int otp) {
        if (user.getOtp() == null || user.getOtpExpiration() == null) {
            throw new EntityAlreadyExistsException("No OTP pending for this user");
        }

        if (user.getOtpExpiration().isBefore(LocalDateTime.now())) {
            throw new BadCredentialsException("OTP has expired. Please request a new one.");
        }

        if (!user.getOtp().equals(otp)) {
            throw new EntityNotFoundException("Invalid OTP");
        }
    }
}

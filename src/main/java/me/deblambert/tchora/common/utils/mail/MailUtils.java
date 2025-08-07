package me.deblambert.tchora.common.utils.mail;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MailUtils {
    private final JavaMailSender javaMailSender;

    @Async
    public void sendOtpConfirmation(String to, String username, Integer otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Confirm your registration");
        message.setText(
                "Hello " + username + ",\n\n" +
                        "Thank you for registering! Your OTP code is: " + otp + "\n\n" +
                        "This code will expire in 8 minutes.\n\n" +
                        "Best regards,\n" +
                        "The Tchora Team"
        );
        this.javaMailSender.send(message);
    }

    @Async
    public void sendOtpResetPassword(String to, String username, Integer otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Confirm your reset password");
        message.setText(
                "Hello " + username + ",\n\n" +
                        "Thank you for reset password! Your OTP code is: " + otp + "\n\n" +
                        "This code will expire in 8 minutes.\n\n" +
                        "Best regards,\n" +
                        "The Tchora Team"
        );
        this.javaMailSender.send(message);
    }

}
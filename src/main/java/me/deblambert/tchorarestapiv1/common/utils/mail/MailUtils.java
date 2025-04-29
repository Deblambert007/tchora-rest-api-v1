package me.deblambert.tchorarestapiv1.common.utils.mail;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;
import org.thymeleaf.TemplateEngine;

@Component
@RequiredArgsConstructor
public class MailUtils {
    private final JavaMailSender javaMailSender;
    private final TemplateEngine templateEngine;

    public void sendMail(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);

        javaMailSender.send(message);
    }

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
        javaMailSender.send(message);
    }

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
        javaMailSender.send(message);
    }
}

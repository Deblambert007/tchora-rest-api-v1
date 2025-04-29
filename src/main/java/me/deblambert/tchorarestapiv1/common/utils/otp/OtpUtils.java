package me.deblambert.tchorarestapiv1.common.utils.otp;

import me.deblambert.tchorarestapiv1.features.user.entities.UserEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Random;

@Component
public class OtpUtils {

    public boolean verifyOtp(UserEntity user, Integer enteredOtp) {
        if (user.getOtpExpiration().isBefore(LocalDateTime.now())) {
            return false;
        }
        return user.getOtp().equals(enteredOtp);
    }

    public Integer generateOtp() {
        Random random = new Random();
        return 100000 + random.nextInt(900000);
    }
}

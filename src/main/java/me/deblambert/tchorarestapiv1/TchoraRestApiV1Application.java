package me.deblambert.tchorarestapiv1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

@EnableWebSecurity
@SpringBootApplication
public class TchoraRestApiV1Application {

    public static void main(String[] args) {
        SpringApplication.run(TchoraRestApiV1Application.class, args);
    }

}

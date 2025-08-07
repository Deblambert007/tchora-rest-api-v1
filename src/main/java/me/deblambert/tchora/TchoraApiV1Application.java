package me.deblambert.tchora;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class TchoraApiV1Application {

    public static void main(String[] args) {
        SpringApplication.run(TchoraApiV1Application.class, args);
    }

}

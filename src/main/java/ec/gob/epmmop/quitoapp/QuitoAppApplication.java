package ec.gob.epmmop.quitoapp;

import ec.gob.epmmop.quitoapp.security.service.AuthService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

@SpringBootApplication
public class QuitoAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(QuitoAppApplication.class, args);
    }

}

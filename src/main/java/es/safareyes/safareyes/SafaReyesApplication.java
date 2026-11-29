package es.safareyes.safareyes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@org.springframework.scheduling.annotation.EnableScheduling
@SpringBootApplication
public class SafaReyesApplication {

    public static void main(String[] args) {
        SpringApplication.run(SafaReyesApplication.class, args);
    }

}

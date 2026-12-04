package com.opendart.springbootproje;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Bölüm 26 ve 31: Uygulamanın giriş noktası. Run As > Spring Boot App ile 8080 portunda ayağa kalkar.
@SpringBootApplication
public class SpringbootprojeApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringbootprojeApplication.class, args);
    }
}

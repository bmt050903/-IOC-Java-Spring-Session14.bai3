package com.example.ss14bai1;

import com.example.ss14bai1.entity.User;
import com.example.ss14bai1.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class Ss14bai1Application {

	public static void main(String[] args) {
		SpringApplication.run(Ss14bai1Application.class, args);
	}


}
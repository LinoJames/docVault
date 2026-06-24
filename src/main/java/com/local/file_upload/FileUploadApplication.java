package com.local.file_upload;

import com.local.file_upload.Repository.UserRepository;
import com.local.file_upload.entity.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class FileUploadApplication {

	public static void main(String[] args) {
		SpringApplication.run(FileUploadApplication.class, args);
	}

    /*@Bean
    CommandLineRunner runner(UserRepository repo, PasswordEncoder encoder) {

        return args -> {
            User user1 = new User("123456789", encoder.encode("admin"));
            User user2 = new User("987654321", encoder.encode("user"));

            repo.save(user1);
            repo.save(user2);
        };
    }*/
}

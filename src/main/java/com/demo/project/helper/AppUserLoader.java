package com.demo.project.helper;

import com.demo.project.entity.AppUser;
import com.demo.project.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@Profile("local")
public class AppUserLoader {

    @Bean
    public CommandLineRunner dataLoader(UserRepository userRepository, PasswordEncoder encoder){
        return args -> {
            if(userRepository.findByUsername("hrishi").isEmpty()){
                AppUser user1 = new AppUser();
                user1.setUsername("hrishi");
                user1.setPassword(encoder.encode("hrishi123"));
                user1.setEnabled(true);

                userRepository.save(user1);

            }
        };

    }
}

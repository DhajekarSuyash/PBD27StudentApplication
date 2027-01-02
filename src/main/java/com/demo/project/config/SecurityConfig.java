package com.demo.project.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.password4j.ScryptPassword4jPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }


//    @Bean
//    public UserDetailsService userDetailsService(){
//
//        UserDetails user1 = User.builder()
//                .username("suyash")
//                .password(passwordEncoder().encode("suyash123"))
//                .build();
//        System.err.println(passwordEncoder().encode("suyash123"));
//        UserDetails user2 = User.builder()
//                .username("apple")
//                .password(passwordEncoder().encode("apple123"))
//                .build();
//        return new InMemoryUserDetailsManager(user1 ,user2);
//    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http){
        http.authorizeHttpRequests(auth ->
                auth.
                        requestMatchers("/allStudent").permitAll()
                        .requestMatchers("/deleteById/**").denyAll()
                        .requestMatchers("/getById/**").authenticated()
                        .anyRequest().authenticated()
                )

                .httpBasic(Customizer.withDefaults());


        return http.build();
    }

}

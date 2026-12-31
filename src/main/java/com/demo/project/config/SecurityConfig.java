package com.demo.project.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http){
        http.authorizeHttpRequests(auth ->
                auth.
                        requestMatchers("/allStudent").permitAll()
                        .requestMatchers("/deleteById").denyAll()
                        .requestMatchers("/getById").authenticated()
                        .anyRequest().authenticated()
                )

                .httpBasic(Customizer.withDefaults());


        return http.build();
    }

}

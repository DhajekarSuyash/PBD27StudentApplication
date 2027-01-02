package com.demo.project.serviceImpl;

import com.demo.project.entity.AppUser;
import com.demo.project.exception.AppUserNotFoundException;
import com.demo.project.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
    @Slf4j
    public class CutomUserDetailsService implements UserDetailsService
    {
        @Autowired
        private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
            AppUser appUser= userRepository.findByUsername(username)
                    .orElseThrow(() -> new AppUserNotFoundException("User is not available"));

            UserDetails user = User.builder()
                    .username(appUser.getUsername())
                    .password(appUser.getPassword())
                    .disabled(!appUser.isEnabled())
                    .build();
            log.info("User details loaded");

        return user;
    }
}

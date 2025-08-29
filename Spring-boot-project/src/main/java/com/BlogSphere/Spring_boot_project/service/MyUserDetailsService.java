package com.BlogSphere.Spring_boot_project.service;

import com.BlogSphere.Spring_boot_project.entity.User;
import com.BlogSphere.Spring_boot_project.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

      Optional<User> optionalUser =  userRepository.findByUsername(username);
      if(optionalUser.isPresent()){
          User user = optionalUser.get();
         return org.springframework.security.core.userdetails.User.builder()
                  .username(user.getUsername())
                  .password(passwordEncoder.encode(user.getPwd()))
                  .roles("USER")
                  .build();
      }
      else {
          throw new UsernameNotFoundException("User not found with username: " + username);
      }
    }
}

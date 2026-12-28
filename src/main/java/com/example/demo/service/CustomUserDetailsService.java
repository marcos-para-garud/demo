//package com.example.demo.service;
//
//import com.example.demo.dto.RegisterRequest;
//import com.example.demo.entity.User;
//import com.example.demo.repository.UserRepository;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//import java.util.Optional;
//
//@Service
//public class CustomUserDetailsService {
//   private final UserRepository userRepository;
//   private final PasswordEncoder passwordEncoder;
//
//    public CustomUserDetailsService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
//        this.userRepository = userRepository;
//        this.passwordEncoder = passwordEncoder;
//    }
//
//    public String login(User user) {
//        String email = user.getEmail();
//       Optional<User> userInDB = userRepository.findByEmail(email);
//       if(userInDB.isEmpty()) {
//           return "User does not exist";
//       }
//       else {
//           boolean isMatched = passwordEncoder.matches(user.getPassword(),  userInDB.get().getPassword());
//           if(isMatched == true)
//           {
//               return "Login successfull";
//           }
//           else {
//               return "Invalid credentials";
//           }
//       }
//
//    }
//}





package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRoles().toArray(new String[0]))
                .build();
    }
}

package com.example.Librarymanagement.Service;

import com.example.Librarymanagement.DTO.LoginRequestDTO;
import com.example.Librarymanagement.DTO.LoginResponseDTO;
import com.example.Librarymanagement.DTO.RegisterRequestDTO;
import com.example.Librarymanagement.Entity.User;
import com.example.Librarymanagement.JWT.JWTService;
import com.example.Librarymanagement.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class AuthenticationService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JWTService jwtService;

    public User registerNormalUser(RegisterRequestDTO registerRequestDTO) {
       if(userRepository.findByUsername(registerRequestDTO.getUsername()).isPresent()){
           throw new RuntimeException("User already registered");
       }
       Set<String> roles =new HashSet<>();
       roles.add("Role_USER");

       User user=new User();
       user.setUsername(registerRequestDTO.getUsername());
       user.setEmail(registerRequestDTO.getEmail());
       user.setPassword(passwordEncoder.encode(registerRequestDTO.getPassword()));
       user.setRoles(roles);

       return userRepository.save(user);
    }

    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDTO.getUsername(),loginRequestDTO.getPassword())
        );
        User user =userRepository.findByUsername(loginRequestDTO.getUsername()).orElseThrow(()->new RuntimeException("User not found"));
        String token =jwtService.generate(user);
        return LoginResponseDTO.builder().token(token).username(user.getUsername()).roles(user.getRoles()).build();
    }

    public User registerAdminUser(RegisterRequestDTO registerRequestDTO) {
        if(userRepository.findByUsername(registerRequestDTO.getUsername()).isPresent()){
            throw new RuntimeException("User already registered");
        }
        Set<String> roles =new HashSet<String>();
        roles.add("ROLE_ADMIN");
        roles.add("ROLE_USER");

        User user=new User();
        user.setUsername(registerRequestDTO.getUsername());
        user.setEmail(registerRequestDTO.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequestDTO.getPassword()));
        user.setRoles(roles);

        return userRepository.save(user);
    }
}

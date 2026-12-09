package com.bp.librarymanagement.service;

import com.bp.librarymanagement.dto.LoginRequestDTO;
import com.bp.librarymanagement.dto.LoginResponseDTO;
import com.bp.librarymanagement.dto.RegisterRequestDTO;
import com.bp.librarymanagement.entity.User;
import com.bp.librarymanagement.jwt.JwtService;
import com.bp.librarymanagement.repository.BookRepository;
import com.bp.librarymanagement.repository.UserRespository;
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
    private UserRespository userRespository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    public User registerNormalUser(RegisterRequestDTO registerRequestDTO) {

       if(userRespository.findByUsername(registerRequestDTO.getUsername()) .isPresent()) {
           throw new RuntimeException("user already registered");
       }

        Set<String> roles = new HashSet<>();
        roles.add("ROLE_USER");
        User user = new User();
        user.setUsername(registerRequestDTO.getUsername());
        user.setPassword(passwordEncoder.encode(registerRequestDTO.getPassword()));
        user.setEmail(registerRequestDTO.getEmail());
        user.setRoles(roles);
        userRespository.save(user);
        return user;

    }


    public User registerAdminUser(RegisterRequestDTO registerRequestDTO) {
        if(userRespository.findByUsername(registerRequestDTO.getUsername()).isPresent()){
            throw new RuntimeException("admin user already registered");
        }

        Set<String> roles = new HashSet<>();
        roles.add("ROLE_USER");
        roles.add("ROLE_ADMIN");
        User user = new User();
        user.setUsername(registerRequestDTO.getUsername());
        user.setEmail(registerRequestDTO.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequestDTO.getPassword()));
        user.setRoles(roles);
        userRespository.save(user);
        return user;
    }


    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO){
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDTO.getUsername(),loginRequestDTO.getPassword()));

        User user = userRespository.findByUsername(loginRequestDTO.getUsername()).orElseThrow(() -> new RuntimeException("user not found"));

        String token = jwtService.generateToken(user);


        LoginResponseDTO loginResponseDTO = new LoginResponseDTO();
        loginResponseDTO.setToken(token);
        return loginResponseDTO;

    }



}

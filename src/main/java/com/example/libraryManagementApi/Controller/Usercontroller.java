package com.example.libraryManagementApi.Controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.libraryManagementApi.Database.Userrepo;
import com.example.libraryManagementApi.Model.Athuuser;
import com.example.libraryManagementApi.Service.Userservice;
import com.example.libraryManagementApi.utils.JwtUtil;

import lombok.RequiredArgsConstructor;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class Usercontroller {
    private final Userrepo userrepo;
    private final Userservice userservice;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<String> registeruser(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String password = passwordEncoder.encode(body.get("password"));

        
        if(userrepo.findByEmail(email).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exists");
        }
        userservice.createuser(Athuuser.builder().email(email).password(password).build());
        return new ResponseEntity<>("Registered successfully",HttpStatus.CREATED);
        
    }
    @PostMapping("/Login")
    public ResponseEntity<?> loginuser(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String password = body.get("password");

        var userOptional= userrepo.findByEmail(email);
        if(userOptional.isEmpty()){
            return new ResponseEntity<>("User Not Registered",HttpStatus.UNAUTHORIZED);
        }
        Athuuser user = userOptional.get();
        if(!passwordEncoder.matches(password, user.getPassword())){
            return new ResponseEntity<>("Invalid user",HttpStatus.UNAUTHORIZED);
        }
        String token = jwtUtil.generateToken(email);
        return ResponseEntity.ok(Map.of("token", token));
        
    }
    
    
}

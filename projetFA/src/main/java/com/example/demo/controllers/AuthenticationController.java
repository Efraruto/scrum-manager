package com.example.demo.controllers;

import com.example.demo.entites.Utilisateur;
import com.example.demo.repositories.UtilisateurRepository;
import com.example.demo.security.JwtService;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final UtilisateurRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    //1.Pour S'INSCRIRE
    @PostMapping("/register")
    public ResponseEntity<AuthenticationResponse> register(@RequestBody Utilisateur request) {
        var user = Utilisateur.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .build();

        repository.save(user);
        var jwtToken = jwtService.generateToken(user);

        //On renvoie le Token ET le Rôle
        return ResponseEntity.ok(AuthenticationResponse.builder()
                .token(jwtToken)
                .role(user.getRole().name())
                .build());
    }

    //2.Pour SE CONNECTER
    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> login(@RequestBody Utilisateur request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        var user = repository.findByEmail(request.getEmail()).orElseThrow();
        var jwtToken = jwtService.generateToken(user);

        // on renvoie le Rôle
        return ResponseEntity.ok(AuthenticationResponse.builder()
                .token(jwtToken)
                .role(user.getRole().name())
                .build());
    }
}

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
class AuthenticationResponse {
    private String token;
    private String role;
}
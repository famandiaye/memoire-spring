package com.agrisenegal.agrisenegal_api.auth.services;

import com.agrisenegal.agrisenegal_api.auth.Repository.UserRepository;
import com.agrisenegal.agrisenegal_api.auth.dto.*;
import com.agrisenegal.agrisenegal_api.auth.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthenticationResponse register(RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email déjà utilisé");
        }

        // 1. Récupérer le rôle demandé depuis la requête
        Role demande = request.getRoleDemande();

        // 2. Sécurité : Empêcher quelqu'un de s'inscrire directement comme ADMIN
        if (demande == Role.ADMIN) {
            demande = null;
        }

        // 3. Construction de l'utilisateur avec les deux rôles
        User user = User.builder()
                .prenom(request.getPrenom())
                .nom(request.getNom())
                .email(request.getEmail())
                .motDePasse(passwordEncoder.encode(request.getMotDePasse()))
                .numeroTelephone(request.getNumeroTelephone())
                .role(Role.ACHETEUR)      // Rôle par défaut octroyé immédiatement
                .roleDemande(demande)      // Rôle souhaité (ex: VENDEUR, AGRICULTEUR)
                .isActif(true)
                .build();

        userRepository.save(user);
        String token = jwtService.generateToken(user);
        return AuthenticationResponse.builder().token(token).build();
    }

    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getMotDePasse()
                    )
            );
        } catch (AuthenticationException e) {
            throw new BadCredentialsException("Identifiants invalides ou compte désactivé");
        }

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BadCredentialsException("Utilisateur non trouvé"));

        String token = jwtService.generateToken(user);
        return AuthenticationResponse.builder().token(token).build();
    }
}
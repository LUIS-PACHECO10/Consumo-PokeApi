package com.prueba.consumopokeapi.controller;

import com.prueba.consumopokeapi.dto.AuthRequest;
import com.prueba.consumopokeapi.util.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    // Usuario y contraseña ejemplo.
    private static final String DEMO_USER = "admin";
    private static final String DEMO_PASS = "admin123";

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        System.out.println("DEBUG >>> usuario: " + request.getUsuario() + " | pwd: " + request.getPwd());

        if (request.getUsuario() == null || request.getPwd() == null) {
            return ResponseEntity.badRequest().body(Map.of("mensaje", "Usuario y contraseña requeridos"));
        }

        if (DEMO_USER.equals(request.getUsuario()) && DEMO_PASS.equals(request.getPwd())) {
            String token = JwtUtil.generateToken(request.getUsuario());
            return ResponseEntity.ok(Map.of("token", token));
        } else {
            return ResponseEntity.status(401).body(Map.of("mensaje", "Credenciales inválidas"));
        }
    }

}

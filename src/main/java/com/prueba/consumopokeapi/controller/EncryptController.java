package com.prueba.consumopokeapi.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Map;

@RestController
@RequestMapping("api/cifrado")
public class EncryptController {

    @PostMapping
    public ResponseEntity<?> encryptText(@RequestBody Map<String, String> body) {
        try {
            String texto = body.get("texto");
            if (texto == null || texto.isBlank()) {
                return ResponseEntity.badRequest().body(Map.of("mensaje", "Se requiere llenar el campo 'texto'"));
            }

            // Genero la clave AES
            KeyGenerator keyGen = KeyGenerator.getInstance("AES");
            keyGen.init(128);
            SecretKey secretKey = keyGen.generateKey();

            // Genero vector de inicialización
            byte[] ivBytes = new byte[16];
            new SecureRandom().nextBytes(ivBytes);
            IvParameterSpec iv = new IvParameterSpec(ivBytes);

            // Configuro el Cipher
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey, iv);

            // Cifro el texto
            byte[] encryptedBytes = cipher.doFinal(texto.getBytes());

            // Codifico a B64
            String textoCifrado = Base64.getEncoder().encodeToString(encryptedBytes);
            String clave = Base64.getEncoder().encodeToString(secretKey.getEncoded());
            String vector = Base64.getEncoder().encodeToString(ivBytes);

            return ResponseEntity.ok(Map.of(
                    "cadena de entrada", texto,
                    "cadena cifrada", textoCifrado,
                    "clave B64", clave,
                    "vector inicializacion", vector
            ));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of(
                    "mensaje", "Error al cifrar el texto",
                    "error", e.getMessage()
            ));
        }
    }
}

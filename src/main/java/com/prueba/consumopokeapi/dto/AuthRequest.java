package com.prueba.consumopokeapi.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class AuthRequest {

    private String usuario;
    private String pwd;
}

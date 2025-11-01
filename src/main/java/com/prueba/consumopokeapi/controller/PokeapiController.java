package com.prueba.consumopokeapi.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@RestController
@RequestMapping("api/poke")
public class PokeapiController {

    @GetMapping("/ditto")
    public ResponseEntity<String> getDitto(){
        RestTemplate restTemplate = new RestTemplate();
        String pokeApiUrl = "https://pokeapi.co/api/v2/pokemon/ditto";
        String response = restTemplate.getForObject(pokeApiUrl, String.class);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{nombre}")
    public ResponseEntity<?> getPokemonByName(@PathVariable String nombre){
        RestTemplate restTemplate = new RestTemplate();
        String pokeApiUrl = "https://pokeapi.co/api/v2/pokemon/" + nombre;
        try {
            String response = restTemplate.getForObject(pokeApiUrl, String.class);
            return ResponseEntity.ok(response);
        } catch (org.springframework.web.client.HttpClientErrorException.NotFound e) {
            // Pokémon no encontrado
            return ResponseEntity.status(404)
                    .body(Map.of("mensaje", "Pokémon '" + nombre + "' no encontrado"));
        } catch (Exception e) {
            // Otro error
            return ResponseEntity.status(500)
                    .body(Map.of("mensaje", "Error al consultar la PokeAPI", "error", e.getMessage()));
        }
    }

}

package com.prueba.consumopokeapi.controller;

import com.prueba.consumopokeapi.entities.Items;
import com.prueba.consumopokeapi.service.ItemsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/items")
@CrossOrigin
public class ItemsController {

    @Autowired
    private ItemsService itemsService;

    //guardo el item nuevo
    @PostMapping
    public ResponseEntity<Void> saveNew(@RequestBody Items item){
        itemsService.saveItem(item);
        return ResponseEntity.status(201).build();
    }

    //listo todos los items
    @GetMapping
    public List<Items> itemsList(){
        return itemsService.listAllItems();
    }

    //busco por ID
    @GetMapping("/{id}")
    public Items getItemById(@PathVariable Long id) {
        return itemsService.getItemById(id);
    }

    //edito por ID
    @PutMapping("/{id}")
    public Items updateItem(@PathVariable Long id, @RequestBody Items item) {
        return itemsService.updateItem(id, item);
    }

    //elimino por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        itemsService.deleteItem(id);
        return ResponseEntity.noContent().build();
    }

    //filtro los items por nombre
    @PostMapping("/filter")
    public ResponseEntity<?> getItemsByNombre(@RequestBody Map<String, String> filtro){
        String nombre = filtro.getOrDefault("nombre", "");
        List<Items> items = itemsService.listItemsByNombre(nombre);
        if (items.isEmpty()) {
            return ResponseEntity.status(404)
                    .body(Map.of("mensaje", "No se encontraron items con el nombre " + nombre));
        }
        return ResponseEntity.ok(items);
    }
}

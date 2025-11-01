package com.prueba.consumopokeapi.service;

import com.prueba.consumopokeapi.entities.Items;

import java.util.List;

public interface ItemsService {

    List<Items> listAllItems();
    List<Items> listItemsByNombre(String nombre);

    Items getItemById (Long id);
    void saveItem (Items item);
    Items updateItem(Long id, Items item);
    void deleteItem (Long id);
}

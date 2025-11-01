package com.prueba.consumopokeapi.service;

import com.prueba.consumopokeapi.entities.Items;
import com.prueba.consumopokeapi.repository.ItemsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ItemsServiceImplements implements ItemsService{

    @Autowired
    private ItemsRepository itemsRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Items> listAllItems() {
        return itemsRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Items> listItemsByNombre(String nombre) {
        if(nombre == null || nombre.isEmpty()){
            return itemsRepository.findAll();
        }
        return itemsRepository.findByNombreContainingIgnoreCase(nombre);
    }

    @Override
    public void saveItem(Items item) {
        itemsRepository.save(item);
    }

    @Override
    public Items updateItem(Long id, Items item) {
        Items existing = itemsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item no encontrado con id: " + id));

        existing.setNombre(item.getNombre());
        existing.setDescripcion(item.getDescripcion());

        return itemsRepository.save(existing);
    }

    @Override
    public void deleteItem(Long id) {
        Items existing = itemsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item no encontrado con id: " + id));
        itemsRepository.delete(existing);
    }

    @Override
    @Transactional(readOnly = true)
    public Items getItemById(Long id) {
        return itemsRepository.findById(id).orElse(null);
    }

}

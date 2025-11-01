package com.prueba.consumopokeapi.repository;

import com.prueba.consumopokeapi.entities.Items;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemsRepository extends JpaRepository <Items, Long> {

    //realizo el filtro por nombre del item
    List<Items> findByNombreContainingIgnoreCase(String nombre);
}

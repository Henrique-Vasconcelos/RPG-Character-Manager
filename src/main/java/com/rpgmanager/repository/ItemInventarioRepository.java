package com.rpgmanager.repository;

import com.rpgmanager.model.ItemInventario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;    

public interface ItemInventarioRepository extends JpaRepository<ItemInventario, Long> {
    List<ItemInventario> findByPersonagemId(Long personagemId);

}

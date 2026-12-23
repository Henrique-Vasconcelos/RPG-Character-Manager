package com.rpgmanager.repository;

import com.rpgmanager.model.Pericia;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PericiaRepository extends JpaRepository<Pericia, Long> {
    List<Pericia> findByPersonagemId(Long personagemId);
}

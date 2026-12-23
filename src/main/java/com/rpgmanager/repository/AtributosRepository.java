package com.rpgmanager.repository;

import com.rpgmanager.model.Atributos;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;


public interface AtributosRepository extends JpaRepository<Atributos, Long> {
     Optional<Atributos> findByPersonagemId(Long personagemId);

}

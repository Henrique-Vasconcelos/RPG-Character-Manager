package com.rpgmanager.repository;

import com.rpgmanager.model.Personagem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PersonagemRepository extends JpaRepository<Personagem, Long> {
List<Personagem> findByUsuarioId(Long usuarioId);
List<Personagem> findByCampanhaId(Long campanhaId);

}

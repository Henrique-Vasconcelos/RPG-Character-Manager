package com.rpgmanager.repository;

import com.rpgmanager.model.Campanha;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface CampanhaRepository extends JpaRepository<Campanha, Long> {
    Optional<Campanha> findByCodigoConvite(String codigoConvite);
    List<Campanha> findByMestreId(Long mestreId);
}

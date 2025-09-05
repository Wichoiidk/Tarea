package com.project.actividaad.Repo;

import com.project.actividaad.model.Camion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CamionRepository extends JpaRepository<Camion, Long> {
    boolean existsByPlaca(String placa); // ✅ Correcto
}


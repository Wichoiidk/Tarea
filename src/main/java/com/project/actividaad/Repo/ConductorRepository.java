package com.project.actividaad.Repo;

import com.project.actividaad.model.Conductor;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ConductorRepository extends JpaRepository<Conductor, Long> {
    boolean existsByCorreo(String correo); //
}



package com.veterinaria.api_mascotas.repositorio;

import com.veterinaria.api_mascotas.modelo.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MascotaRepositorio extends JpaRepository<Mascota, Long> {
}
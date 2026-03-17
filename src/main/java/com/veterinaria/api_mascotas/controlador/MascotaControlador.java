package com.veterinaria.api_mascotas.controlador;

import com.veterinaria.api_mascotas.modelo.Mascota;
import com.veterinaria.api_mascotas.repositorio.MascotaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/mascotas")
public class MascotaControlador {

    @Autowired
    private MascotaRepositorio mascotaRepositorio;

    // 1. Obtener todas las mascotas
    @GetMapping
    public List<Mascota> obtenerTodas() {
        return mascotaRepositorio.findAll();
    }

    // 2. Crear una nueva mascota
    @PostMapping
    public Mascota crearMascota(@RequestBody Mascota mascota) {
        return mascotaRepositorio.save(mascota);
    }
}
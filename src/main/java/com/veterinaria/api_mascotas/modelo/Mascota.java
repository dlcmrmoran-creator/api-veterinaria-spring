package com.veterinaria.api_mascotas.modelo;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "mascotas")
public class Mascota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String especie;

    private String raza;
    private Integer edad;
    private LocalDate fechaNacimiento;

    @Column(nullable = false)
    private String duenoNombre;

    private String duenoTelefono;
    private String duenoEmail;
    private Double peso;
    private String color;
    private String alergias;
    private String observaciones;

    // Constructor vacío (OBLIGATORIO para JPA)
    public Mascota() {}

    // Getters y Setters (TODOS necesarios)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }

    public String getRaza() { return raza; }
    public void setRaza(String raza) { this.raza = raza; }

    public Integer getEdad() { return edad; }
    public void setEdad(Integer edad) { this.edad = edad; }

    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public String getDuenoNombre() { return duenoNombre; }
    public void setDuenoNombre(String duenoNombre) { this.duenoNombre = duenoNombre; }

    public String getDuenoTelefono() { return duenoTelefono; }
    public void setDuenoTelefono(String duenoTelefono) { this.duenoTelefono = duenoTelefono; }

    public String getDuenoEmail() { return duenoEmail; }
    public void setDuenoEmail(String duenoEmail) { this.duenoEmail = duenoEmail; }

    public Double getPeso() { return peso; }
    public void setPeso(Double peso) { this.peso = peso; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public String getAlergias() { return alergias; }
    public void setAlergias(String alergias) { this.alergias = alergias; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
}
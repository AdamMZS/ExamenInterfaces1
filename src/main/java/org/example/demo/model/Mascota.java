package org.example.demo.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import lombok.Data;

import java.time.LocalDate;

@Data
public class Mascota {
    private String nombre;
    private String especie;
    private LocalDate fechaNacimiento;
    private String propietario;
    private String telefono;
    private final ObservableList<Visita> visitas = FXCollections.observableArrayList();

    public Mascota(String nombre, String especie, LocalDate fechaNacimiento, String propietario, String telefono) {
        this.nombre = nombre;
        this.especie = especie;
        this.fechaNacimiento = fechaNacimiento;
        this.propietario = propietario;
        this.telefono = telefono;
    }

    public String getNombre() { return nombre; }
    public String getEspecie() { return especie; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public String getPropietario() { return propietario; }
    public String getTelefono() { return telefono; }
    public ObservableList<Visita> getVisitas() { return visitas; }

    public double getTotalVisitas() {
        return visitas.stream().mapToDouble(Visita::getImporte).sum();
    }
}
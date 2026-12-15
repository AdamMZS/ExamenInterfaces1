package org.example.demo.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.time.LocalDate;

public class Mascota {
    private String nombre;
    private String especie;
    private LocalDate fechaAlta;
    private String propietario;
    private String telefono;
    private final ObservableList<Visita> visitas = FXCollections.observableArrayList();

    public Mascota(String nombre, String especie, LocalDate fechaAlta, String propietario, String telefono) {
        this.nombre = nombre;
        this.especie = especie;
        this.fechaAlta = fechaAlta;
        this.propietario = propietario;
        this.telefono = telefono;
    }

    public String getNombre() { return nombre; }
    public String getEspecie() { return especie; }
    public LocalDate getFechaAlta() { return fechaAlta; }
    public String getPropietario() { return propietario; }
    public String getTelefono() { return telefono; }
    public ObservableList<Visita> getVisitas() { return visitas; }

    public double getTotalVisitas() {
        return visitas.stream().mapToDouble(Visita::getImporte).sum();
    }
}
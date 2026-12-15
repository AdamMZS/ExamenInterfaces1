package org.example.demo.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;

public class Mascota {
    private String nombre;
    private String especie;
    private LocalDate fechaNacimiento;
    private String propietario;
    private String telefono;
    private String motivo;
    private double precio;
    private final ObservableList<Visita> visitas = FXCollections.observableArrayList();

    public Mascota(String nombre, String especie, LocalDate fechaNacimiento, String propietario, String telefono, double precio,String motivo) {
        this.nombre = nombre;
        this.especie = especie;
        this.fechaNacimiento = fechaNacimiento;
        this.propietario = propietario;
        this.telefono = telefono;
        this.precio = precio;
        this.motivo = motivo;
    }
    public Mascota(String nombre, String especie, LocalDate fechaNacimiento, String propietario, String telefono) {
        this(nombre, especie, fechaNacimiento, propietario, telefono, 0.0, "");
    }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }

    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public String getPropietario() { return propietario; }
    public void setPropietario(String propietario) { this.propietario = propietario; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public ObservableList<Visita> getVisitas() { return visitas; }

    public double getTotalVisitas() {
        return visitas.stream().mapToDouble(Visita::getImporte).sum();
    }
}
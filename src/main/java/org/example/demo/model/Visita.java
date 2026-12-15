package org.example.demo.model;

import java.time.LocalDate;

public class Visita {
    private LocalDate fecha;
    private String motivo;
    private double importe;

    public Visita(LocalDate fecha, String motivo, double importe) {
        this.fecha = fecha;
        this.motivo = motivo;
        this.importe = importe;
    }

    public LocalDate getFecha() { return fecha; }
    public String getMotivo() { return motivo; }
    public double getImporte() { return importe; }
}
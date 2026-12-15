package org.example.demo.dao;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.example.demo.model.Mascota;
import org.example.demo.model.Visita;

import java.time.LocalDate;

public class MascotaMemoriaDAO {

    private static MascotaMemoriaDAO instancia;
    private final ObservableList<Mascota> mascotas = FXCollections.observableArrayList();

    private MascotaMemoriaDAO() {
        cargarDatosEjemplo();
    }

    public static MascotaMemoriaDAO getInstance() {
        if (instancia == null) {
            instancia = new MascotaMemoriaDAO();
        }
        return instancia;
    }
    //Ejemplos de datos ya que no hay base de datos se inician por constructor, aunque me faltan H4 H7 y H8 por tiempo
    private void cargarDatosEjemplo() {
        Mascota m1 = new Mascota("Thor", "Perro", LocalDate.of(2022, 5, 14), "Elena Gómez", "611111222", 45.0, "Revisión y desparasitación");
        m1.getVisitas().addAll(
                new Visita(LocalDate.of(2026, 1, 12), "Vacunación anual", 60.0),
                new Visita(LocalDate.of(2026, 3, 5), "Revisión y desparasitación", 45.0)
        );

        Mascota m2 = new Mascota("Misu", "Gato", LocalDate.of(2023, 10, 1), "David Pérez", "611333444", 95.0, "Limpieza dental");
        m2.getVisitas().add(
                new Visita(LocalDate.of(2026, 2, 20), "Limpieza dental", 95.0)
        );

        Mascota m3 = new Mascota("Piolín", "Ave", LocalDate.of(2024, 5, 19), "Sara Navarro", "611555666", 35.0, "Revisión de plumaje y uñas");
        m3.getVisitas().add(
                new Visita(LocalDate.of(2026, 1, 30), "Revisión de plumaje y uñas", 35.0)
        );

        Mascota m4 = new Mascota("Rocky", "Perro", LocalDate.of(2021, 7, 9), "Pablo Torres", "611777888", 0.0, "Revisión general");

        Mascota m5 = new Mascota("Nube", "Gato", LocalDate.of(2023, 1, 22), "Marta Díaz", "611999000", 80.0, "Analítica general");
        m5.getVisitas().add(
                new Visita(LocalDate.of(2026, 3, 10), "Analítica general", 80.0)
        );

        Mascota m6 = new Mascota("Coco", "Conejo", LocalDate.of(2024, 8, 4), "Rubén Castro", "611222333", 0.0, "Chequeo inicial");

        mascotas.addAll(m1, m2, m3, m4, m5, m6);
    }

    public ObservableList<Mascota> findAll() {
        return mascotas;
    }

    public void save(Mascota mascota) {
        mascotas.add(mascota);
    }

    public void delete(Mascota mascota) {
        mascotas.remove(mascota);
    }

    public void addVisita(Mascota mascota, Visita visita) {
        mascota.getVisitas().add(visita);
    }
}
package cesur.dam.huellas.dao;

import cesur.dam.huellas.models.Mascota;
import cesur.dam.huellas.models.Visita;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;

public class MascotaDAO {

    public static final String[] ESPECIES = {"Perro", "Gato", "Conejo", "Ave"};

    private static ObservableList<Mascota> mascotas = FXCollections.observableArrayList();
    private static int siguienteIdMascota = 1;
    private static int siguienteIdVisita = 1;

    static {
        Mascota toby = new Mascota(siguienteIdMascota++, "Toby", "Perro", LocalDate.of(2019, 4, 12), "Ana López", "611223344");
        Mascota luna = new Mascota(siguienteIdMascota++, "Luna", "Gato", LocalDate.of(2021, 8, 3), "Carlos Ruiz", "622334455");
        Mascota rocky = new Mascota(siguienteIdMascota++, "Rocky", "Perro", LocalDate.of(2017, 1, 25), "María Gómez", "633445566");
        Mascota nala = new Mascota(siguienteIdMascota++, "Nala", "Gato", LocalDate.of(2022, 11, 9), "Pedro Sánchez", "644556677");
        Mascota copito = new Mascota(siguienteIdMascota++, "Copito", "Conejo", LocalDate.of(2023, 3, 17), "Lucía Martín", "655667788");
        Mascota kiwi = new Mascota(siguienteIdMascota++, "Kiwi", "Ave", LocalDate.of(2024, 6, 1), "Javier Torres", "666778899");

        mascotas.addAll(toby, luna, rocky, nala, copito, kiwi);

        registrarVisita(toby, LocalDate.of(2026, 9, 10), "Vacunación", 35.0);
        registrarVisita(toby, LocalDate.of(2026, 11, 20), "Revisión", 25.0);
        registrarVisita(luna, LocalDate.of(2026, 10, 5), "Desparasitación", 20.0);
        registrarVisita(rocky, LocalDate.of(2026, 7, 14), "Cirugía", 180.0);
        registrarVisita(copito, LocalDate.of(2026, 12, 1), "Revisión", 22.5);
    }

    public static ObservableList<Mascota> getMascotas() {
        return mascotas;
    }

    public static void insertar(String nombre, String especie, LocalDate fechaNacimiento,
                                String nombreDueno, String telefonoDueno) {
        mascotas.add(new Mascota(siguienteIdMascota++, nombre, especie, fechaNacimiento, nombreDueno, telefonoDueno));
    }

    public static void borrar(Mascota mascota) {
        mascotas.remove(mascota);
    }

    public static void registrarVisita(Mascota mascota, LocalDate fecha, String motivo, double importe) {
        mascota.getVisitas().add(new Visita(siguienteIdVisita++, fecha, motivo, importe));
        if (mascota.getUltimaVisita() == null || fecha.isAfter(mascota.getUltimaVisita())) {
            mascota.setUltimaVisita(fecha);
        }
    }

    public static int contarEspecie(String especie) {
        int cont = 0;
        for (Mascota m : mascotas) {
            if (m.getEspecie().equals(especie)) {
                cont++;
            }
        }
        return cont;
    }

    public static double totalFacturado() {
        double total = 0;
        for (Mascota m : mascotas) {
            total += m.getTotalFacturado();
        }
        return total;
    }
}

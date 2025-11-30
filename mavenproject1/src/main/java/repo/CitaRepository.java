/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repo;

/**
 *
 * @author quent
 */
import model.Cita;
import model.Medico;
import model.Consultorio;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;

public class CitaRepository {

    private Cita[] citas;
    private int contador;

    public CitaRepository(int capacidad) {
        this.citas = new Cita[capacidad];
        this.contador = 0;
    }

    public boolean agregar(Cita cita) {
        if (contador >= citas.length) {
            return false;
        }
        if (buscarPorId(cita.getIdCita()) != null) {
            return false;
        }
        citas[contador++] = cita;
        return true;
    }

    public Cita buscarPorId(int idCita) {
        for (int i = 0; i < contador; i++) {
            if (citas[i].getIdCita() == idCita) {
                return citas[i];
            }
        }
        return null;
    }

    public Cita[] obtenerPorFecha(LocalDate fecha) {
        Cita[] temp = new Cita[contador];
        int k = 0;
        for (int i = 0; i < contador; i++) {
            LocalDateTime fh = citas[i].getFechaHora();
            if (fh.toLocalDate().equals(fecha)) {
                temp[k++] = citas[i];
            }
        }
        return Arrays.copyOf(temp, k);
    }

    public Cita[] obtenerPorMedico(Medico medico) {
        Cita[] temp = new Cita[contador];
        int k = 0;
        for (int i = 0; i < contador; i++) {
            if (citas[i].getMedico() != null &&
                citas[i].getMedico().equals(medico)) {
                temp[k++] = citas[i];
            }
        }
        return Arrays.copyOf(temp, k);
    }

    public Cita[] obtenerPorPacienteDni(String dniPaciente) {
        Cita[] temp = new Cita[contador];
        int k = 0;
        for (int i = 0; i < contador; i++) {
            if (citas[i].getPaciente() != null &&
                citas[i].getPaciente().getDni().equals(dniPaciente)) {
                temp[k++] = citas[i];
            }
        }
        return Arrays.copyOf(temp, k);
    }

    // Vérifier si un médecin ou un consultorio est déjà pris à une date/heure
    public boolean existeCitaEnHorario(Medico medico, Consultorio consultorio,
                                       LocalDateTime fechaHora) {
        for (int i = 0; i < contador; i++) {
            Cita c = citas[i];
            if (c.getFechaHora().equals(fechaHora)) {
                if (c.getMedico().equals(medico) || c.getConsultorio().equals(consultorio)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean eliminarPorId(int idCita) {
        for (int i = 0; i < contador; i++) {
            if (citas[i].getIdCita() == idCita) {
                for (int j = i; j < contador - 1; j++) {
                    citas[j] = citas[j + 1];
                }
                citas[contador - 1] = null;
                contador--;
                return true;
            }
        }
        return false;
    }

    public Cita[] obtenerTodas() {
        return Arrays.copyOf(citas, contador);
    }

    public int getCantidad() {
        return contador;
    }
}

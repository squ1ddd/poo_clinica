package service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import model.Cita;
import model.Consultorio;
import model.Medico;
import model.Paciente;
import repo.CitaRepository;

public class AgendaService {

    private CitaRepository citaRepo;

    public AgendaService(CitaRepository citaRepo) {
        this.citaRepo = citaRepo;
    }

    public Cita crearCita(LocalDateTime fechaHora,
                          String modalidad,
                          Paciente paciente,
                          Medico medico,
                          Consultorio consultorio) {

        boolean existeConflicto = citaRepo.existeCitaEnHorario(medico, consultorio, fechaHora);
        if (existeConflicto) {
            return null;
        }

        int nuevoId = citaRepo.getCantidad() + 1;

        Cita nueva = new Cita(
                nuevoId,
                fechaHora,
                modalidad,
                "PROGRAMADA",  
                paciente,
                medico,
                consultorio
        );

        boolean ok = citaRepo.agregar(nueva);
        if (!ok) {
            return null;
        }

        return nueva;
    }

    public Cita[] listarTodasLasCitas() {
        return citaRepo.obtenerTodas();
    }

    public Cita[] listarCitasPorFecha(LocalDate fecha) {
        return citaRepo.obtenerPorFecha(fecha);
    }

    public Cita buscarPorId(int idCita) {
        return citaRepo.buscarPorId(idCita);
    }

    public boolean cambiarEstadoCita(int idCita, String nuevoEstado) {
        Cita c = citaRepo.buscarPorId(idCita);
        if (c == null) return false;
        c.setEstado(nuevoEstado);
        return true;
    }

    public boolean eliminarCita(int idCita) {
        return citaRepo.eliminarPorId(idCita);
    }

    public int getCantidad() {
        return citaRepo.getCantidad();
    }
}

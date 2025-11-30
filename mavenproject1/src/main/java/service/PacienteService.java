/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

/**
 *
 * @author quent
 */
import model.Paciente;
import repo.PacienteRepository;
import java.time.LocalDate;

public class PacienteService {

    private PacienteRepository pacienteRepo;

    public PacienteService(PacienteRepository pacienteRepo) {
        this.pacienteRepo = pacienteRepo;
    }

    public boolean registrarPaciente(String dni,
                                     String nombres,
                                     String apellidos,
                                     String telefono,
                                     String email,
                                     LocalDate fechaNacimiento,
                                     String sexo,
                                     String contactoEmergencia) {

        Paciente existente = pacienteRepo.buscarPorDni(dni);
        if (existente != null) {
            System.out.println("Ya existe un paciente con DNI: " + dni);
            return false;
        }

        Paciente p = new Paciente(dni, nombres, apellidos, telefono, email,
                                  fechaNacimiento, sexo, contactoEmergencia);
        pacienteRepo.agregar(p);
        return true;
    }

    public Paciente buscarPorDni(String dni) {
        return pacienteRepo.buscarPorDni(dni);
    }

    public Paciente[] listarPacientes() {
        return pacienteRepo.obtenerTodos();
    }

    public boolean eliminarPaciente(String dni) {
        Paciente existente = pacienteRepo.buscarPorDni(dni);
        if (existente == null) {
            return false;
        }
        pacienteRepo.eliminarPorDni(dni);
        return true;
    }

    public boolean actualizarTelefono(String dni, String nuevoTelefono) {
        Paciente p = pacienteRepo.buscarPorDni(dni);
        return p != null;
    }
}

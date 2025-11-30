package repo;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author quent
 */
import model.Paciente;
import java.util.Arrays;

public class PacienteRepository {

    private Paciente[] pacientes;
    private int contador;

    public PacienteRepository(int capacidad) {
        this.pacientes = new Paciente[capacidad];
        this.contador = 0;
    }

    public boolean agregar(Paciente paciente) {
        if (contador >= pacientes.length) {
            return false; // tableau plein
        }
        // éviter doublon de DNI
        if (buscarPorDni(paciente.getDni()) != null) {
            return false;
        }
        pacientes[contador++] = paciente;
        return true;
    }

    public Paciente buscarPorDni(String dni) {
        for (int i = 0; i < contador; i++) {
            if (pacientes[i].getDni().equals(dni)) {
                return pacientes[i];
            }
        }
        return null;
    }

    public boolean eliminarPorDni(String dni) {
        for (int i = 0; i < contador; i++) {
            if (pacientes[i].getDni().equals(dni)) {
                // décaler vers la gauche
                for (int j = i; j < contador - 1; j++) {
                    pacientes[j] = pacientes[j + 1];
                }
                pacientes[contador - 1] = null;
                contador--;
                return true;
            }
        }
        return false;
    }

    public Paciente[] obtenerTodos() {
        return Arrays.copyOf(pacientes, contador);
    }

    public int getCantidad() {
        return contador;
    } 
}

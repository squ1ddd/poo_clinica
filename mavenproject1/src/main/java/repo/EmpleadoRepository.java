/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repo;

/**
 *
 * @author quent
 */
import model.Empleado;
import model.Medico;
import java.util.Arrays;

public class EmpleadoRepository {

    private Empleado[] empleados;
    private int contador;

    public EmpleadoRepository(int capacidad) {
        this.empleados = new Empleado[capacidad];
        this.contador = 0;
    }

    public boolean agregar(Empleado empleado) {
        if (contador >= empleados.length) {
            return false;
        }
        if (buscarPorCodigo(empleado.getCodigoEmpleado()) != null) {
            return false;
        }
        empleados[contador++] = empleado;
        return true;
    }

    public Empleado buscarPorCodigo(String codigoEmpleado) {
        for (int i = 0; i < contador; i++) {
            if (empleados[i].getCodigoEmpleado().equals(codigoEmpleado)) {
                return empleados[i];
            }
        }
        return null;
    }

    public Empleado[] obtenerPorRol(String rol) {
        Empleado[] temp = new Empleado[contador];
        int k = 0;
        for (int i = 0; i < contador; i++) {
            if (empleados[i].getRol().equalsIgnoreCase(rol)) {
                temp[k++] = empleados[i];
            }
        }
        return Arrays.copyOf(temp, k);
    }

    public Medico[] obtenerMedicos() {
        // filtre spécifique pour les médecins
        Medico[] temp = new Medico[contador];
        int k = 0;
        for (int i = 0; i < contador; i++) {
            if (empleados[i] instanceof Medico) {
                temp[k++] = (Medico) empleados[i];
            }
        }
        return Arrays.copyOf(temp, k);
    }

    public boolean eliminarPorCodigo(String codigoEmpleado) {
        for (int i = 0; i < contador; i++) {
            if (empleados[i].getCodigoEmpleado().equals(codigoEmpleado)) {
                for (int j = i; j < contador - 1; j++) {
                    empleados[j] = empleados[j + 1];
                }
                empleados[contador - 1] = null;
                contador--;
                return true;
            }
        }
        return false;
    }

    public Empleado[] obtenerTodos() {
        return Arrays.copyOf(empleados, contador);
    }

    public int getCantidad() {
        return contador;
    }  
}

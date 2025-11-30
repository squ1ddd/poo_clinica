/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repo;

/**
 *
 * @author quent
 */
import model.Consultorio;
import java.util.Arrays;

public class ConsultorioRepository {

    private Consultorio[] consultorios;
    private int contador;

    public ConsultorioRepository(int capacidad) {
        this.consultorios = new Consultorio[capacidad];
        this.contador = 0;
    }

    public boolean agregar(Consultorio consultorio) {
        if (contador >= consultorios.length) {
            return false;
        }
        if (buscarPorCodigo(consultorio.getCodigo()) != null) {
            return false;
        }
        consultorios[contador++] = consultorio;
        return true;
    }

    public Consultorio buscarPorCodigo(String codigo) {
        for (int i = 0; i < contador; i++) {
            if (consultorios[i].getCodigo().equals(codigo)) {
                return consultorios[i];
            }
        }
        return null;
    }

    public Consultorio[] obtenerPorEstado(String estado) {
        Consultorio[] temp = new Consultorio[contador];
        int k = 0;
        for (int i = 0; i < contador; i++) {
            if (consultorios[i].getEstado().equalsIgnoreCase(estado)) {
                temp[k++] = consultorios[i];
            }
        }
        return Arrays.copyOf(temp, k);
    }

    public boolean eliminarPorCodigo(String codigo) {
        for (int i = 0; i < contador; i++) {
            if (consultorios[i].getCodigo().equals(codigo)) {
                for (int j = i; j < contador - 1; j++) {
                    consultorios[j] = consultorios[j + 1];
                }
                consultorios[contador - 1] = null;
                contador--;
                return true;
            }
        }
        return false;
    }

    public Consultorio[] obtenerTodos() {
        return Arrays.copyOf(consultorios, contador);
    }

    public int getCantidad() {
        return contador;
    }
}

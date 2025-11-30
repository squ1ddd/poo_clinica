/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author quent
 */
public class Recepcionista extends Empleado {
    public Recepcionista(String dni, String nombres, String apellidos, String telefono, String email,
                         String codigoEmpleado) {
        super(dni, nombres, apellidos, telefono, email, codigoEmpleado, "RECEPCIONISTA");
    }
}

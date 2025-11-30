/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package model;

/**
 *
 * @author quent
 */

public abstract class Empleado extends Persona {
    protected String codigoEmpleado;
    protected String rol;

    public Empleado() {}

    public Empleado(String dni, String nombres, String apellidos, 
                    String telefono, String email,
                    String codigoEmpleado, String rol) {
        super(dni, nombres, apellidos, telefono, email);
        this.codigoEmpleado = codigoEmpleado;
        this.rol = rol;
    }

    public String getCodigoEmpleado() {
        return codigoEmpleado;
    }

    public void setCodigoEmpleado(String codigoEmpleado) {
        this.codigoEmpleado = codigoEmpleado;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
}

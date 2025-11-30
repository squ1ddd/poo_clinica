/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author quent
 */
public class Medico extends Empleado {
    private String especialidad;
    private String numeroColegiatura;

    public Medico() {}

    public Medico(String dni, String nombres, String apellidos, String telefono, String email,
                  String codigoEmpleado, String especialidad, String numeroColegiatura) {
        super(dni, nombres, apellidos, telefono, email, codigoEmpleado, "MEDICO");
        this.especialidad = especialidad;
        this.numeroColegiatura = numeroColegiatura;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getNumeroColegiatura() {
        return numeroColegiatura;
    }

    public void setNumeroColegiatura(String numeroColegiatura) {
        this.numeroColegiatura = numeroColegiatura;
    }
    
    
}

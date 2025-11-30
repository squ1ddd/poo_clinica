/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDate;

public class Paciente extends Persona {
    private LocalDate fechaNacimiento;
    private String sexo;
    private String contactoEmergencia;

    public Paciente() {}

    public Paciente(String dni, String nombres, String apellidos, 
                    String telefono, String email,
                    LocalDate fechaNacimiento, String sexo, String contactoEmergencia) {
        super(dni, nombres, apellidos, telefono, email);
        this.fechaNacimiento = fechaNacimiento;
        this.sexo = sexo;
        this.contactoEmergencia = contactoEmergencia;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getContactoEmergencia() {
        return contactoEmergencia;
    }

    public void setContactoEmergencia(String contactoEmergencia) {
        this.contactoEmergencia = contactoEmergencia;
    }
    
}

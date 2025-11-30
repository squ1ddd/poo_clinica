/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author quent
 */
import java.time.LocalDate;

public class ResultadoOrden {
    private LocalDate fechaResultado;   
    private String descripcion;
    private String archivo;

    public ResultadoOrden() {
    }

    public ResultadoOrden(LocalDate fechaResultado,
                          String descripcion, String archivo) {
        this.fechaResultado = fechaResultado;
        this.descripcion = descripcion;
        this.archivo = archivo;
    }

    public LocalDate getFechaResultado() {
        return fechaResultado;
    }

    public void setFechaResultado(LocalDate fechaResultado) {
        this.fechaResultado = fechaResultado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getArchivo() {
        return archivo;
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
    }
    
}

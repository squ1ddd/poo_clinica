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
import java.util.ArrayList;
import java.util.List;

public class Receta {
    private int idReceta;
    private LocalDate fecha;                 
    private List<ItemReceta> medicamentos;  

    public Receta() {
        medicamentos = new ArrayList<>();
    }

    public Receta(int idReceta, LocalDate fecha) {
        this();
        this.idReceta = idReceta;
        this.fecha = fecha;
    }

    public int getIdReceta() {
        return idReceta;
    }

    public void setIdReceta(int idReceta) {
        this.idReceta = idReceta;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public List<ItemReceta> getMedicamentos() {
        return medicamentos;
    }

    public void setMedicamentos(List<ItemReceta> medicamentos) {
        this.medicamentos = medicamentos;
    }
    
}

package model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author quent
 */
public abstract class OrdenDiagnostico {
    protected int idOrden;
    protected String tipo;
    protected String estado;

    public OrdenDiagnostico() {
    }

    public OrdenDiagnostico(int idOrden, String tipo, String estado) {
        this.idOrden = idOrden;
        this.tipo = tipo;
        this.estado = estado;
    }  
}

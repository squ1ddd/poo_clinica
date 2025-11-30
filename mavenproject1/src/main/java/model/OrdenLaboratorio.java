/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author quent
 */
public class OrdenLaboratorio extends OrdenDiagnostico {
    private String tipoPrueba;

    public OrdenLaboratorio() {
    }

    public OrdenLaboratorio(int idOrden, String tipo, String estado,
                            String tipoPrueba) {
        super(idOrden, tipo, estado);
        this.tipoPrueba = tipoPrueba;
    }

    public String getTipoPrueba() {
        return tipoPrueba;
    }

    public void setTipoPrueba(String tipoPrueba) {
        this.tipoPrueba = tipoPrueba;
    }
    
}

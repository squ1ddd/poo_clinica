/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author quent
 */
public class OrdenProcedimiento extends OrdenDiagnostico {
    private String descripcionProcedimiento;

    public OrdenProcedimiento() {
    }

    public OrdenProcedimiento(int idOrden, String tipo, String estado,
                              String descripcionProcedimiento) {
        super(idOrden, tipo, estado);
        this.descripcionProcedimiento = descripcionProcedimiento;
    }

    public String getDescripcionProcedimiento() {
        return descripcionProcedimiento;
    }

    public void setDescripcionProcedimiento(String descripcionProcedimiento) {
        this.descripcionProcedimiento = descripcionProcedimiento;
    }
    
}

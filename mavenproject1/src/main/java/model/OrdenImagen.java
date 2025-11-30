/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author quent
 */
public class OrdenImagen extends OrdenDiagnostico {
    private String tipoEstudio;

    public OrdenImagen() {
    }

    public OrdenImagen(int idOrden, String tipo, String estado,
                       String tipoEstudio) {
        super(idOrden, tipo, estado);
        this.tipoEstudio = tipoEstudio;
    }

    public String getTipoEstudio() {
        return tipoEstudio;
    }

    public void setTipoEstudio(String tipoEstudio) {
        this.tipoEstudio = tipoEstudio;
    }
}

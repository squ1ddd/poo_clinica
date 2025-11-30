/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author quent
 */
import java.util.ArrayList;
import java.util.List;

public class ConsultaClinica {
    private int idConsulta;
    private String motivo;
    private String antecedentes;
    private SignosVitales signosVitales;
    private String examenFisico;
    private List<String> diagnosticos;
    private String plan;
    private String resumenClinico;

    private Cita cita;
    private List<Receta> recetas;
    private List<OrdenDiagnostico> ordenes;

    public ConsultaClinica() {
        diagnosticos = new ArrayList<>();
        recetas = new ArrayList<>();
        ordenes = new ArrayList<>();
    }

    public ConsultaClinica(int idConsulta, String motivo,
                           String antecedentes, SignosVitales signosVitales,
                           String examenFisico, String plan,
                           String resumenClinico, Cita cita) {
        this();
        this.idConsulta = idConsulta;
        this.motivo = motivo;
        this.antecedentes = antecedentes;
        this.signosVitales = signosVitales;
        this.examenFisico = examenFisico;
        this.plan = plan;
        this.resumenClinico = resumenClinico;
        this.cita = cita;
    }

    public int getIdConsulta() {
        return idConsulta;
    }

    public void setIdConsulta(int idConsulta) {
        this.idConsulta = idConsulta;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getAntecedentes() {
        return antecedentes;
    }

    public void setAntecedentes(String antecedentes) {
        this.antecedentes = antecedentes;
    }

    public SignosVitales getSignosVitales() {
        return signosVitales;
    }

    public void setSignosVitales(SignosVitales signosVitales) {
        this.signosVitales = signosVitales;
    }

    public String getExamenFisico() {
        return examenFisico;
    }

    public void setExamenFisico(String examenFisico) {
        this.examenFisico = examenFisico;
    }

    public List<String> getDiagnosticos() {
        return diagnosticos;
    }

    public void setDiagnosticos(List<String> diagnosticos) {
        this.diagnosticos = diagnosticos;
    }

    public String getPlan() {
        return plan;
    }

    public void setPlan(String plan) {
        this.plan = plan;
    }

    public String getResumenClinico() {
        return resumenClinico;
    }

    public void setResumenClinico(String resumenClinico) {
        this.resumenClinico = resumenClinico;
    }

    public Cita getCita() {
        return cita;
    }

    public void setCita(Cita cita) {
        this.cita = cita;
    }

    public List<Receta> getRecetas() {
        return recetas;
    }

    public void setRecetas(List<Receta> recetas) {
        this.recetas = recetas;
    }

    public List<OrdenDiagnostico> getOrdenes() {
        return ordenes;
    }

    public void setOrdenes(List<OrdenDiagnostico> ordenes) {
        this.ordenes = ordenes;
    }


}
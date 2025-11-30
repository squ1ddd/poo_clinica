/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repo;

/**
 *
 * @author quent
 */
import model.Factura;
import java.time.LocalDate;
import java.util.Arrays;

public class FacturaRepository {

    private Factura[] facturas;
    private int contador;

    public FacturaRepository(int capacidad) {
        this.facturas = new Factura[capacidad];
        this.contador = 0;
    }

    public boolean agregar(Factura factura) {
        if (contador >= facturas.length) {
            return false;
        }
        if (buscarPorId(factura.getIdFactura()) != null) {
            return false;
        }
        facturas[contador++] = factura;
        return true;
    }

    public Factura buscarPorId(int idFactura) {
        for (int i = 0; i < contador; i++) {
            if (facturas[i].getIdFactura() == idFactura) {
                return facturas[i];
            }
        }
        return null;
    }

    public Factura[] obtenerPorFecha(LocalDate fecha) {
        Factura[] temp = new Factura[contador];
        int k = 0;
        for (int i = 0; i < contador; i++) {
            if (facturas[i].getFecha().equals(fecha)) {
                temp[k++] = facturas[i];
            }
        }
        return Arrays.copyOf(temp, k);
    }

    public Factura[] obtenerTodas() {
        return Arrays.copyOf(facturas, contador);
    }

    public int getCantidad() {
        return contador;
    } 
}
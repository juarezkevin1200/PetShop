/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package KYRL.petshop;

import java.io.Serializable;

/**
 *
 * @author Sala1
 */
public class VentaProducto implements Serializable {
    private Productos IdProducto;
    private int Cantidad;

    public Productos getIdProducto() {
        return IdProducto;
    }

    public void setIdProducto(Productos IdProducto) {
        this.IdProducto = IdProducto;
    }

    public int getCantidad() {
        return Cantidad;
    }

    public void setCantidad(int Cantidad) {
        this.Cantidad = Cantidad;
    }
}

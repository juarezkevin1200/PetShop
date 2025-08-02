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
public class VentaProductoCliente extends VentaProducto implements Serializable{
    private Clientes C;

    public Clientes getC() {
        return C;
    }

    public void setC(Clientes C) {
        this.C = C;
    }
    
    public String NomCliente()
    {
        return C.getNombre();
    }
}

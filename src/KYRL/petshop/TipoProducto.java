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
public class TipoProducto extends Productos implements Serializable {
    private Tipo P;

    public Tipo getP() {
        return P;
    }

    public void setP(Tipo P) {
        this.P = P;
    }
    
     @Override
    public String toString() {
        String Prod;
        Prod="Nombre:"+Nombre+"Descripcion:"+Descripcion+"Tipo : " + P;
        return Prod;
    }
}

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package KYRL.petshop;

import java.io.Serializable;
import java.util.ArrayList;

/**
 *
 * @author Sala1
 */
public class Ventas implements Serializable{
    ArrayList<VentaProducto> Venta;
    String Fecha;
    int idVenta;
    
    public void setidVenta(int index){
       this.idVenta = index;
    }
    
    Ventas(){
        Venta=new ArrayList();
        idVenta = 0;
    }
    
    void addProducto(VentaProducto V)
    {
        Venta.add(V);
    }
    
    public int getNumProducto()
    {
        return Venta.size();
    }
    
    public VentaProducto getProducto(int index)
    {
        return Venta.get(index);
    }
    
    public int getIdVenta()
    {
        return idVenta;
    }
    
    public void setFecha(String Fecha){
        this.Fecha = Fecha;
    }

    public String getFecha() {
        return Fecha;
    }

   
    
    
}

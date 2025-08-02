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
public class Tienda implements Serializable {
    ArrayList<Productos> Inventario;
    ArrayList<Ventas> Venta;
    ArrayList<Mascota> Mascotas;
    
    Tienda()
    {
        Inventario=new ArrayList();
        Venta=new ArrayList();
        Mascotas = new ArrayList();
    }
    
    public void addProducto(Productos P)
    {
        Inventario.add(P);
    }
    
    public void addProductos(String N, String D)
    {
        Productos Temporal;
        Temporal=new Productos();
        Temporal.setNombre(N);
        Temporal.setDescripcion(D);
        addProducto(Temporal);  
    }
    
    public boolean eliminarProducto(int index)
    {
        Inventario.remove(index);
        return true;
    }
    
    public int getNumProductos()
    {
        return Inventario.size();
    }
    
    public Productos getProducto(int index)
    {
        return Inventario.get(index);
    }
    
    
    
    public void addVenta(Ventas V)
    {
        Venta.add(V);
    }
    
    public int getNumVentas()
    {
        return Venta.size();
    }
    
    public Ventas getVenta(int index)
    {
        return Venta.get(index);
    }
    
    public void addMascota(Mascota M)
    {
        this.Mascotas.add(M);
    }
    
    
    public boolean eliminarMascota(int index)
    {
        Mascotas.remove(index);
        return true;
    }
    
    public int getNumMascotas()
    {
        return Mascotas.size();
    }
    
    public Mascota getMascota(int index)
    {
        return Mascotas.get(index);
    }
}

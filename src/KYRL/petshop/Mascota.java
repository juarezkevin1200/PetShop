/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package KYRL.petshop;

import java.io.Serializable;
import java.util.Calendar;



/**
 *
 * @author Sala1
 */
public class Mascota implements Serializable{
    private String Tipo;
    private String Nombre;
    private int Edad;
    private String Genero;
    private String FechadeRescate;
    

    public String getTipo() {
        return Tipo;
    }

    public void setTipo(String Tipo) {
        this.Tipo = Tipo;
    }

    public int getEdad() {
        return Edad;
    }

    public void setEdad(int Edad) {
        this.Edad = Edad;
    }

    public String getGenero() {
        return Genero;
    }

    public void setGenero(String Genero) {
        this.Genero = Genero;
    }

    public String getFechadeRescate() {
        return FechadeRescate;
    }

    public void setFechadeRescate(String FechadeRescate) {
        this.FechadeRescate = FechadeRescate;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    
}

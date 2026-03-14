/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import com.google.gson.annotations.Expose;

/**
 *
 * @author Deavi
 */
public class Departamento {
    @Expose private String nombre, ubicacion, telefono;
    private int id;
    
    public Departamento() {
    }

    public Departamento(String Nombre, String Ubicacion, String Telefono, int Id) {
        nombre = Nombre;
        ubicacion = Ubicacion;
        telefono = Telefono;
        id = Id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}

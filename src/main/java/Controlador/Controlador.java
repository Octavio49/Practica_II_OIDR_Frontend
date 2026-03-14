/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.Departamento;
import Modelo.DepartamentoService;
import java.util.ArrayList;

/**
 *
 * @author Deavi
 */
public class Controlador {
    private final DepartamentoService service = new DepartamentoService();
    
    public int save(String nom, String ubi, String tel){
        Departamento Ob = new Departamento();
        Ob.setNombre(nom);
        Ob.setUbicacion(ubi);
        Ob.setTelefono(tel);
        return service.Post(Ob);
    }
    
    public Departamento GetOne(int id){
        return service.GetOne(id);
    }
    
    public ArrayList<Departamento> GetAll(){
        return service.GetAll();
    }
    
    public boolean Modify(int id, String nom, String ubi, String tel){
        Departamento dep = new Departamento();
        dep.setNombre(nom);
        dep.setUbicacion(ubi);
        dep.setTelefono(tel);
        return service.Modify(id, dep);
    }
    
    public boolean Delete(int id){
        return service.Delete(id);
    }
    

}

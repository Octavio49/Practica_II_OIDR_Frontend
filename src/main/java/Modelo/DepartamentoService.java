/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.lang.reflect.Type;

/**
 *
 * @author Deavi
 */
public class DepartamentoService {
    private final String urlBase = "https://practica-ii-oidr-backend.onrender.com/departamentos";
    
    public int Post(Departamento dep){
        try{
            Gson gson = new GsonBuilder().excludeFieldsWithoutExposeAnnotation().create();
            Gson gsonR = new Gson();
            String json = gson.toJson(dep);
            
            //Es como postman
            HttpClient client = HttpClient.newHttpClient();
            
            //Es cuando se configura la url, metodo y body en postman
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(urlBase))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();
            
            //Es la respuesta de postman
            HttpResponse<String> response = client.send(request, 
                HttpResponse.BodyHandlers.ofString());
            
            System.out.println("Status: " + response.statusCode());
            
            //Se convierte a objeto para regresar el id
            
            String respuesta = response.body();
            Departamento depR = gsonR.fromJson(respuesta, Departamento.class);
            
            return depR.getId();
        } catch (Exception e){
            e.printStackTrace();
        }
        return -1;
    }
    
    public Departamento GetOne(int id){
        try{
            Gson gson = new Gson();
            
            HttpClient client = HttpClient.newHttpClient();
            
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(urlBase + "/" + id))
                .GET()
                .build();
            
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            
            System.out.print("Status: " + response.statusCode());
            
            String respuesta = response.body();
            if(respuesta == null || respuesta.isEmpty()){
            return new Departamento();
            }
            Departamento depR = gson.fromJson(respuesta, Departamento.class);
            
            return depR;
        }catch (Exception e){
            e.printStackTrace();
            return new Departamento();
        }
    }
    
    public ArrayList<Departamento> GetAll(){
        try{
            Gson gson = new Gson();
        
            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(urlBase))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.print("Status " + response.statusCode()); 
            
            String respuesta = response.body();
            if(respuesta == null || respuesta.isEmpty()){
            return new ArrayList<Departamento>();
            }
            //Creamos un tipo. Gson convertira a este tipo
            Type tipo = new TypeToken<ArrayList<Departamento>>(){}.getType();
            ArrayList<Departamento> lista = gson.fromJson(respuesta, tipo);
            return lista;
  
        }catch (Exception e){
            e.printStackTrace();
            return new ArrayList<Departamento>();
        }   
    }
    
    public Boolean Modify(int id, Departamento dep){
        try{
            Gson gson = new GsonBuilder().excludeFieldsWithoutExposeAnnotation().create();
            String json = gson.toJson(dep);
            
            HttpClient client = HttpClient.newHttpClient();
            
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(urlBase + "/" + id))
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .build();
            
            HttpResponse<String> response = client.send(request, 
                HttpResponse.BodyHandlers.ofString());
            
            System.out.println("Status: " + response.statusCode());
            
            String respuesta = response.body();
            if(respuesta == null || respuesta.isEmpty()){
            return false;
            }
            return true;
        } catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean Delete(int id){
        try{
            Departamento verificar = GetOne(id);
            if(verificar.getId() != 0){
            
            HttpClient client = HttpClient.newHttpClient();
            
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(urlBase+ "/" + id))
                    .DELETE()
                    .build();
            
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            
            System.out.print("Status " + response.statusCode());
            return true;
            } else{
                return false;
            }
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }
         
}

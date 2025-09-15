package Modelo;

// @author Matías Correa, Grupo 2, Comisión 2;

import java.util.HashSet;

 
public class Alumno {
    private int legajo;
    private String apellido;
    private String nombre;
    private HashSet materias;

    public Alumno(int legajo, String apellido, String nombre) {
        this.legajo = legajo;
        this.apellido = apellido;
        this.nombre = nombre;
    }

    public int getLegajo() {
        return legajo;
    }

    public void setLegajo(int legajo) {
        this.legajo = legajo;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public HashSet getMaterias() {
        return materias;
    }

    public void setMaterias(HashSet materias) {
        this.materias = materias;
    }
    
    //este es un comentario para commitear algo de prueba
 
    public void agregarMateria(Materia m){
        materias.add(m);
        System.out.println("Materia agregada correctamente");
    }
    
    public int cantidadMaterias(){
        return materias.size();
    }
    
}

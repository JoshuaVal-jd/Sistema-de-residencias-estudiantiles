package com.mycompany.institucion;
import java.util.ArrayList;

// Contiene los estudiantes asignados y limita la capacidad a cinco.
public class Apartamento {
    private String idApartamento;
    private String nombreApartamento;
    private ArrayList<Estudiante> listaEstudiantes;

    public Apartamento(String id, String nombre) {
        this.idApartamento = id;
        this.nombreApartamento = nombre;
        this.listaEstudiantes = new ArrayList<>();
    }
    
    public String getApartamento(){
        return nombreApartamento;
    }

    public boolean agregarEstudiante(Estudiante estudiante) {
        if (listaEstudiantes.size() < 5) {  // Solo permite hasta 5 estudiantes
            listaEstudiantes.add(estudiante);
            return true;
        }
        return false;
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return listaEstudiantes;
    }

    public String toString() {
        return "Apartamento: " + nombreApartamento + ", Estudiantes: " + listaEstudiantes.size();
    }
}

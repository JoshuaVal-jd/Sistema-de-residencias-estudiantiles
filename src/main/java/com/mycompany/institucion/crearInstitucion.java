package com.mycompany.institucion;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

// Administra las colecciones de la institución y las asignaciones de estudiantes.
public class crearInstitucion {
    private String nombreInstitucion;
    private ArrayList<Residencia> listaResidencias;
    private ArrayList<Apartamento> listaApartamentos;
    private ArrayList<Estudiante> listaEstudiantes;

    public crearInstitucion(String nombre) {
        this.nombreInstitucion = nombre;
        this.listaResidencias = new ArrayList<>();
        this.listaApartamentos = new ArrayList<>();
        this.listaEstudiantes = new ArrayList<>();
    }
    
    public String getNombre(){
        return nombreInstitucion;
    }

    public boolean agregarResidencia(Residencia residencia) {
        for (Residencia i : listaResidencias) {
            if (i.getResidencia().equals(residencia.getResidencia())) {
                return false; // Residencia ya existe
            }
        }
        listaResidencias.add(residencia);
        return true;
    }

    public boolean agregarApartamento(String nombreResidencia, Apartamento apartamento) {
        for (Residencia residencia : listaResidencias) {
            if (residencia.getResidencia().equals(nombreResidencia)) {
                return residencia.agregarApartamento(apartamento);
            }
        }
        return false; // Residencia no encontrada
    }

    public boolean agregarEstudiante(String nombreResidencia, String nombreApartamento, Estudiante estudiante) {
        for (Residencia residencia : listaResidencias) {
            for (Apartamento apartamento : residencia.getApartamentos()) {
                if (apartamento.getApartamento().equals(nombreApartamento)) {
                    if (listaEstudiantes.stream().noneMatch(e -> e.getCarnet().equals(estudiante.getCarnet()))) { // Verifica si el estudiante ya está en algún apartamento
                        if (apartamento.agregarEstudiante(estudiante)) {
                            listaEstudiantes.add(estudiante);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public void listaEstudiantesOrdenada() {
        Collections.sort(listaEstudiantes, Comparator.comparing(Estudiante::getNombre));
        for (Estudiante estudiante : listaEstudiantes) {
            System.out.println(estudiante);
        }
    }

    public void listaCompleta() {
        for (Residencia residencia : listaResidencias) {
            System.out.println(residencia);
            for (Apartamento apartamento : residencia.getApartamentos()) {
                System.out.println(apartamento);
                for (Estudiante estudiante : apartamento.getEstudiantes()) {
                    System.out.println(estudiante);
                }
            }
        }
    }
}

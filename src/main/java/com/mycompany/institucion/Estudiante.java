package com.mycompany.institucion;

// Representa los datos básicos de un estudiante.
public class Estudiante {
    private String carnet;
    private String nombre;
    private int edad;
    private String curso;

    public Estudiante(String carnet, String nombre, int edad, String curso) {
        this.carnet = carnet;
        this.nombre = nombre;
        this.edad = edad;
        this.curso = curso;
    }

    public String getCarnet() { return carnet; }

    public String getNombre() {
        return nombre;
    }

    public String toString() {
        return "Carnet: " + carnet + ", Nombre: " + nombre + ", Curso: " + curso;
    }
}    


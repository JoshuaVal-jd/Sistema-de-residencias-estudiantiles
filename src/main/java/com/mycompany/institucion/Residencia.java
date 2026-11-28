package com.mycompany.institucion;
import java.util.ArrayList;
// Agrupa los apartamentos de una residencia.
public class Residencia {
     private int idResidencia;
    private String nombreResidencia;
    private ArrayList<Apartamento> listaApartamentos;

    public Residencia(int id, String nombre) {
        this.idResidencia = id;
        this.nombreResidencia = nombre;
        this.listaApartamentos = new ArrayList<>();
    }
    
    public String getResidencia(){
        return nombreResidencia;
    }
    
    public boolean agregarApartamento(Apartamento apartamento) {
        // Verificar que el apartamento no esté en otra residencia
        for (Apartamento i : listaApartamentos) {
            if (i.getApartamento().equals(apartamento.getApartamento())) {
                return false; // Apartamento ya existe
            }
        }
        listaApartamentos.add(apartamento);
        return true;
    }

    public ArrayList<Apartamento> getApartamentos() {
        return listaApartamentos;
    }

    public String toString() {
        return "Residencia: " + nombreResidencia;
    }
}

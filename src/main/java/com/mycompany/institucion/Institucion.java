package com.mycompany.institucion;
// Punto de entrada: crea datos ficticios y muestra los listados.
public class Institucion {

    public static void main(String[] args) {
        crearInstitucion institucion = new crearInstitucion("Institucion XYZ");
        System.out.println(institucion.getNombre()+"\n");

        Residencia residencia1 = new Residencia(1, "Residencia Principal");
        Residencia residencia2 = new Residencia(2, "Residencia Norte");
        System.out.println(residencia1.getResidencia());
        System.out.println(residencia2.getResidencia()+"\n");

        Apartamento apartamento1 = new Apartamento("1", "Apartamento 1A");
        Apartamento apartamento2 = new Apartamento("2", "Apartamento 2B");
        System.out.println(apartamento1.getApartamento());
        System.out.println(apartamento2.getApartamento()+"\n");

        Estudiante estudiante1 = new Estudiante("123", "Juan Perez", 20, "Ingenieria");
        Estudiante estudiante2 = new Estudiante("456", "Ana Gomez", 22, "Medicina");
        System.out.println(estudiante1.getNombre());
        System.out.println(estudiante2.getNombre()+"\n");

        if(institucion.agregarResidencia(residencia1)){
            System.out.println("Se agrego correctamente la residencia.\n");
        }
        if(institucion.agregarResidencia(residencia2)){
            System.out.println("Se agrego correctamente la residencia.\n");
        }

        if(institucion.agregarApartamento("Residencia Principal", apartamento1)){
            System.out.println("Se agrego correctamente el apartamento.\n");
        }
        if(institucion.agregarApartamento("Residencia Principal", apartamento2)){
            System.out.println("Se agrego correctamente el apartamento.\n");
        }

        if(institucion.agregarEstudiante("Residencia Principal", "Apartamento 1A", estudiante1)){
            System.out.println("Se agrego correctamente el estudiante.\n");
        }
        if(institucion.agregarEstudiante("Residencia Principal", "Apartamento 2B", estudiante2)){
            System.out.println("Se agrego correctamente el estudiante.\n");
        }

        // Mostrar lista completa de residencias, apartamentos y estudiantes
        System.out.println("Informacion completa de la institucion:");
        institucion.listaCompleta();

        // Mostrar lista de estudiantes ordenados
        System.out.println("\nInformacion de todos los estudiantes:");
        institucion.listaEstudiantesOrdenada();
    }
}

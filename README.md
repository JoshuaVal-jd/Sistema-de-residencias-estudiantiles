# Administración de residencias estudiantiles

> Java · POO

**Propósito:** Modelo de residencias, apartamentos y estudiantes con demostración por consola.

## Funcionamiento general

Crear institución → agregar residencias → agregar apartamentos → asignar estudiantes → imprimir listados.

## Conocimientos aplicados

Composición de objetos, ArrayList, encapsulación, comparación y ordenamiento.

## Ejemplo de uso

Ejecutar el ejemplo de dos residencias y dos estudiantes; comprobar que Ana aparece antes que Juan en el listado ordenado.

## Descripción y alcance del proyecto

Realicé este programa para representar una institución con residencias, apartamentos y estudiantes utilizando programación orientada a objetos en Java. Permite agregar estos elementos, limitar los apartamentos a cinco estudiantes y mostrar la información ordenada.

## Ejecutar

Con JDK instalado, desde esta carpeta:

```bash
javac -d target/classes src/main/java/com/mycompany/institucion/*.java
java -cp target/classes com.mycompany.institucion.Institucion
```

[Manual](docs/MANUAL.md). Es una demostración por consola con datos ficticios definidos en la clase principal, no un sistema interactivo.

Autor: Joshua Valverde Arguedas.

## Documentación complementaria

- [Manual de usuario](docs/MANUAL.md)
- [Documentación técnica](docs/DOCUMENTACION_TECNICA.md)
- [Pruebas y limitaciones](docs/PRUEBAS.md)

**Estado de verificación:** Compilación y ejemplo ejecutados. La asignación busca apartamentos por nombre y no utiliza el parámetro de residencia: evitar nombres repetidos entre residencias hasta corregirlo.

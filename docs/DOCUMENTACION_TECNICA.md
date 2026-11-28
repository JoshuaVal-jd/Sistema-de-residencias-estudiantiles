# Documentación técnica — Administración de residencias estudiantiles

## Propósito y alcance

Modelo de residencias, apartamentos y estudiantes con demostración por consola.

## Arquitectura y organización

Institucion contiene main; crearInstitucion administra las colecciones y verifica carnés repetidos; Residencia agrupa apartamentos; Apartamento limita la ocupación a cinco; Estudiante contiene datos básicos.

## Flujo de ejecución

Crear institución → agregar residencias → agregar apartamentos → asignar estudiantes → imprimir listados.

## Conceptos aplicados

Composición de objetos, ArrayList, encapsulación, comparación y ordenamiento.

## Ejemplo para revisar el comportamiento

Ejecutar el ejemplo de dos residencias y dos estudiantes; comprobar que Ana aparece antes que Juan en el listado ordenado.

## Límites y verificación

Compilación y ejemplo ejecutados. La asignación busca apartamentos por nombre y no utiliza el parámetro de residencia: evitar nombres repetidos entre residencias hasta corregirlo.

Para ejecutar el proyecto consulte el [manual](MANUAL.md) y el [README](../README.md).

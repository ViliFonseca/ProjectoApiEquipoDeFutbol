# ProjectoApiEquipoDeFutbol
# API de Gestión de Torneos

API RESTful desarrollada para administrar torneos deportivos. El sistema permite gestionar equipos y jugadores, programar encuentros, registrar los resultados y calcular la tabla de posiciones de manera automática.

## Tecnologías utilizadas
* Java
* Spring Boot (Web, Data JPA)
* PostgreSQL
* Swagger (OpenAPI)

## Funcionalidades principales
* Gestión de Equipos: Crear y consultar equipos.
* Gestión de Jugadores: Asignar jugadores a equipos específicos.
* Torneos y Partidos: Crear torneos y programar cruces entre equipos locales y visitantes.
* Resultados: Actualizar el marcador de los partidos y cambiar su estado a finalizado.
* Tabla de Posiciones: Algoritmo que calcula los puntos (3 por victoria, 1 por empate) y la diferencia de goles para generar la clasificación actualizada del torneo.

## Cómo ejecutar el proyecto

1. Clonar el repositorio.
2. Asegurarse de tener PostgreSQL en ejecución (local o mediante Docker).
3. Verificar las credenciales de la base de datos en el archivo `src/main/resources/application.properties`.
4. Ejecutar la aplicación desde la clase principal `TorneosApplication.java`.
5. Las tablas de la base de datos se generarán automáticamente.

## Documentación

Una vez que la aplicación esté en ejecución, la interfaz de prueba y la documentación interactiva de los endpoints estarán disponibles a través de Swagger en la siguiente ruta:

http://localhost:8080/swagger-ui/index.html

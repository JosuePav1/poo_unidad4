# Sistema de Contenidos Audiovisuales

**Autor:** Josue Alexander Pavon Pabon
**Carrera:** Desarrollo de Software
**Materia:** Programacion Orientada a Objetos
**Universidad:** Universidad Politecnica Salesiana
**Año:** 2026

---

## Descripcion del Proyecto

Sistema de gestion de contenidos audiovisuales desarrollado en Java con Programacion Orientada a Objetos. Permite organizar y visualizar peliculas, series de TV, documentales, con sus respectivos actores, temporadas e investigadores.

### Problema que resuelve
Centraliza la gestion de distintos tipos de contenidos audiovisuales en una sola aplicacion, aplicando principios SOLID, patron MVC y manejo de archivos CSV.

---

## Caracteristicas Principales

- Herencia: Clases que extienden de ContenidoAudiovisual
- Agregacion: Pelicula con Actor, Documental con Investigador
- Composicion: SerieDeTV con Temporada
- MVC: Separacion en Modelo, Vista y Controlador
- SOLID: SRP, OCP, LSP, ISP, DIP aplicados
- Archivos CSV: Lectura y escritura de datos
- Pruebas Unitarias: JUnit 5 con cobertura de clases principales

---

## Estructura del Proyecto

src/app/Main.java
src/modelo/ContenidoAudiovisual.java
src/modelo/Pelicula.java
src/modelo/SerieDeTV.java
src/modelo/Documental.java
src/modelo/Actor.java
src/modelo/Temporada.java
src/modelo/Investigador.java
src/vista/ConsolaVista.java
src/controlador/SistemaController.java
src/servicio/ArchivoService.java
src/test/PeliculaTest.java
src/test/SerieDeTVTest.java
src/test/DocumentalTest.java
src/test/ArchivoServiceTest.java
datos/actores.csv
datos/investigadores.csv
datos/peliculas.csv
datos/series.csv
datos/documentales.csv

---

## Instrucciones de Instalacion y Uso

### Requisitos
- Java JDK 11 o superior
- Eclipse IDE
- JUnit 5

### Clonar el repositorio

git clone https://github.com/JosuePav1/poo_unidad4.git

### Ejecutar
1. Abrir Eclipse
2. Importar proyecto
3. Ejecutar app/Main.java

### Ejecutar pruebas
1. Click derecho en paquete test
2. Run As > JUnit Test

---

## Principios SOLID Aplicados

SRP: Cada clase tiene una unica responsabilidad
OCP: ContenidoAudiovisual es abstracta, abierta a extension
LSP: Las subclases pueden sustituir a la clase base
ISP: Clases con metodos especificos, sin interfaces enormes
DIP: Dependencia de abstracciones (List, no ArrayList)

---

## Autor

**Josue Alexander Pavon Pabon**
Desarrollo de Software
Universidad Politecnica Salesiana - 2026
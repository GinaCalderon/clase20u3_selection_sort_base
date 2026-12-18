---
name: organizador-sorts-html
description: >-
  Construye un organizador grafico HTML autocontenido que explica el codigo
  y los algoritmos Bubble Sort optimizado, Insertion Sort y Selection Sort en src/.
---

# Guia de Ejecucion: Organizador Grafico de Algoritmos de Ordenamiento

Cuando el docente o estudiante solicite generar el organizador grafico HTML del proyecto, sigue exactamente estos pasos:

1. **Leer el codigo fuente en `src/`:**
   - Revisar `BubbleSortOptimizado.java` para identificar la implementacion del Bubble Sort optimizado.
   - Revisar `InsertionSort.java` para identificar la implementacion del Insertion Sort.
   - Revisar `SelectionSort.java` para identificar la implementacion del Selection Sort.
   - Revisar `OrdenadorObjetosSelection.java` para analizar la aplicacion de Selection Sort en objetos ProductoTienda.
   - Extraer la logica real de los metodos, comparaciones, intercambios, desplazamientos y contadores implementados.
   - No inventar funcionalidades ni modificar los archivos Java originales.

2. **Crear un archivo HTML autocontenido (`organizador_sorts.html`) en la raiz del proyecto:**
   - Utilizar un fondo oscuro legible, estilos CSS limpios y una presentacion visual organizada.
   - Incluir HTML, CSS y JavaScript dentro del mismo archivo, sin dependencias externas obligatorias.
   - El organizador debe contener los siguientes bloques visuales:

   **A. Mapa conceptual y cuadro comparativo:**
   - Explicar que es el ordenamiento y como funcionan los tres algoritmos.
   - Comparar Bubble Sort optimizado, Insertion Sort y Selection Sort.
   - Incluir las comparaciones, intercambios o desplazamientos, mejor caso, peor caso y estabilidad.
   - Presentar la informacion mediante un cuadro comparativo facil de comprender.

   **B. Diagrama visual de pasadas:**
   - Representar paso a paso el funcionamiento de cada algoritmo mediante ejemplos de arreglos.
   - Mostrar como cambian las posiciones de los elementos en cada pasada.
   - Destacar por que Selection Sort realiza como maximo `n - 1` intercambios, ya que solo intercambia cuando `indiceMin != i` al finalizar cada pasada.

   **C. Explicacion guiada del codigo fuente:**
   - Explicar los metodos implementados en los cuatro archivos Java.
   - Describir los ciclos, condiciones, variables y comparaciones principales.
   - Explicar como funcionan los contadores de comparaciones e intercambios cuando esten implementados.
   - Mostrar ejemplos que permitan relacionar el codigo Java con el comportamiento visual de cada algoritmo.
   - Explicar la aplicacion de Selection Sort al ordenar objetos ProductoTienda por su atributo precio.

3. **Respetar el diseno y la presentacion:**
   - Utilizar titulos claros, tarjetas visuales, colores diferenciados y diagramas.
   - Organizar la informacion para que sea facil de leer y comprender.
   - Redactar en espanol claro, con un tono academico y explicaciones sencillas.
   - Evitar saturar el organizador con demasiado texto.

4. **Finalizar la generacion:**
   - Guardar el archivo como `organizador_sorts.html` en la raiz del proyecto.
   - No modificar ni eliminar los archivos originales del proyecto.
   - Mostrar un resumen breve indicando que se genero el organizador HTML y explicar como abrirlo en el navegador.

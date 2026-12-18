import java.util.Arrays;

public class OrdenadorObjetosSelection {

    // TODO 2: Ordenar una copia del arreglo de ProductoTienda por su atributo
    // precio (menor a mayor)
    // aplicando el algoritmo Selection Sort:
    // - Usar getPrecio() en la comparacion datos[j].getPrecio() <
    // datos[indiceMin].getPrecio().
    // - Intercambiar solo cuando indiceMin != i al cierre de la pasada.
    // - Retornar el nuevo arreglo ordenado.

    public ProductoTienda[] ordenarPorPrecio(ProductoTienda[] original) {

        ProductoTienda[] datos = Arrays.copyOf(original, original.length);

        for (int i = 0; i < datos.length - 1; i++) {

            int indiceMin = i;

            for (int j = i + 1; j < datos.length; j++) {

                if (datos[j].getPrecio() < datos[indiceMin].getPrecio()) {
                    indiceMin = j;
                }
            }

            if (indiceMin != i) {
                ProductoTienda temporal = datos[i];
                datos[i] = datos[indiceMin];
                datos[indiceMin] = temporal;
            }
        }

        return datos;
    }
}
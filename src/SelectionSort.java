import java.util.Arrays;

public class SelectionSort {

    // TODO 1: Implementar Selection Sort ascendente contando comparaciones e
    // intercambios.
    // - Copiar original en un nuevo arreglo datos.
    // - En cada pasada i (0 hasta n - 2), buscar indiceMin desde j = i + 1 hasta n
    // - 1.
    // - Incrementar comparaciones en cada evaluacion (datos[j] < datos[indiceMin]).
    // - Solo si indiceMin != i, intercambiar datos[i] con datos[indiceMin] e
    // incrementar intercambios.
    // - Retornar new MetricasOrdenamiento(datos, comparaciones, intercambios).
    public MetricasOrdenamiento ordenar(int[] original) {

        int[] datos = Arrays.copyOf(original, original.length);

        int comparaciones = 0;
        int intercambios = 0;

        for (int i = 0; i < datos.length - 1; i++) {

            int indiceMin = i;

            for (int j = i + 1; j < datos.length; j++) {

                comparaciones++;

                if (datos[j] < datos[indiceMin]) {
                    indiceMin = j;
                }
            }

            if (indiceMin != i) {
                int temporal = datos[i];
                datos[i] = datos[indiceMin];
                datos[indiceMin] = temporal;

                intercambios++;
            }
        }

        return new MetricasOrdenamiento(datos, comparaciones, intercambios);
    }
}

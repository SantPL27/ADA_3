import java.util.*;

public class OrdenacionInterna {

    public static void mergeSort(List<Producto> lista, int inicio, int fin) {
        if (inicio >= fin) return;

        int medio = (inicio + fin) / 2;

        mergeSort(lista, inicio, medio);
        mergeSort(lista, medio + 1, fin);

        merge(lista, inicio, medio, fin);
    }

    private static void merge(List<Producto> lista, int inicio, int medio, int fin) {
        List<Producto> temp = new ArrayList<>();
        int i = inicio, j = medio + 1;

        while (i <= medio && j <= fin) {
            if (lista.get(i).getNombre().compareTo(lista.get(j).getNombre()) <= 0)
                temp.add(lista.get(i++));
            else
                temp.add(lista.get(j++));
        }

        while (i <= medio) temp.add(lista.get(i++));
        while (j <= fin) temp.add(lista.get(j++));

        for (int k = 0; k < temp.size(); k++)
            lista.set(inicio + k, temp.get(k));
    }
}

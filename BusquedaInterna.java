import java.util.*;

public class BusquedaInterna {

    public static int busquedaBinaria(List<Producto> lista, String target, int inicio, int fin) {
        if (inicio > fin) return -1;

        int medio = (inicio + fin) / 2;
        int cmp = lista.get(medio).getNombre().compareToIgnoreCase(target);

        if (cmp == 0) return medio;
        else if (cmp > 0)
            return busquedaBinaria(lista, target, inicio, medio - 1);
        else
            return busquedaBinaria(lista, target, medio + 1, fin);
    }
}

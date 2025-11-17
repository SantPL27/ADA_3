import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static String ruta = "libros.csv";

    public static void main(String[] args) {

        List<Producto> lista = CargarProductos.cargar(ruta);

        int op;
        do {
            System.out.println("\n========= SISTEMA DE LIBRERÍA =========");
            System.out.println("1. Listar libros");
            System.out.println("2. Añadir libro");
            System.out.println("3. Editar libro");
            System.out.println("4. Eliminar libro");
            System.out.println("5. Ordenar (MergeSort Recursivo)");
            System.out.println("6. Buscar (BinarySearch Recursivo)");
            System.out.println("7. Generar Códigos (Backtracking)");
            System.out.println("8. Guardar");
            System.out.println("9. Salir");
            System.out.print("Elija opción: ");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1 : listar(lista);
                case 2 : añadir(lista);
                case 3 : editar(lista);
                case 4 : eliminar(lista);
                case 5 : ordenar(lista);
                case 6 : buscar(lista);
                case 7 : generarCodigos();
                case 8 : guardar(lista);
                case 9 : System.out.println("Saliendo...");
                default : System.out.println("Opción inválida");
            }

        } while (op != 9);
    }

    // ------------------ FUNCIONES ----------------------

    static void listar(List<Producto> lista) {
        System.out.println("\n=== LISTA DE LIBROS ===");
        lista.forEach(System.out::println);
    }

    static void añadir(List<Producto> lista) {
        System.out.print("Código: ");
        String cod = sc.nextLine();

        System.out.print("Nombre: ");
        String nom = sc.nextLine();

        System.out.print("Precio: ");
        double pre = sc.nextDouble();

        System.out.print("Stock: ");
        int sto = sc.nextInt(); sc.nextLine();

        lista.add(new Producto(cod, nom, pre, sto));
        System.out.println("Libro añadido.");
    }

    static void editar(List<Producto> lista) {
        System.out.print("Ingrese código a editar: ");
        String cod = sc.nextLine();

        for (Producto p : lista) {
            if (p.getCodigo().equals(cod)) {
                System.out.print("Nuevo nombre: ");
                p.setNombre(sc.nextLine());

                System.out.print("Nuevo precio: ");
                p.setPrecio(sc.nextDouble());

                System.out.print("Nuevo stock: ");
                p.setStock(sc.nextInt());
                sc.nextLine();

                System.out.println("Libro actualizado.");
                return;
            }
        }
        System.out.println("Código no encontrado.");
    }

    static void eliminar(List<Producto> lista) {
        System.out.print("Código a eliminar: ");
        String cod = sc.nextLine();

        lista.removeIf(p -> p.getCodigo().equals(cod));
        System.out.println("Libro eliminado (si existía).");
    }

    static void ordenar(List<Producto> lista) {
        OrdenacionInterna.mergeSort(lista, 0, lista.size() - 1);
        System.out.println("Ordenado correctamente.");
    }

    static void buscar(List<Producto> lista) {
        System.out.print("Nombre a buscar: ");
        String nom = sc.nextLine();

        OrdenacionInterna.mergeSort(lista, 0, lista.size() - 1);

        int pos = BusquedaInterna.busquedaBinaria(lista, nom, 0, lista.size() - 1);

        if (pos >= 0)
            System.out.println("Encontrado: " + lista.get(pos));
        else
            System.out.println("No encontrado.");
    }

    static void generarCodigos() {
        System.out.print("Caracteres (ej: ABC123): ");
        String chars = sc.nextLine();

        System.out.print("Longitud: ");
        int len = sc.nextInt(); sc.nextLine();

        GeneradorCodigos.generarCodigos(chars, len);
    }

    static void guardar(List<Producto> lista) {
        CargarProductos.guardar(ruta, lista);
        System.out.println("Datos guardados en: " + ruta);
    }
}

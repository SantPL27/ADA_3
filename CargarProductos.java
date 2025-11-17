import java.io.*;
import java.util.*;

public class CargarProductos {

    public static List<Producto> cargar(String ruta) {
        List<Producto> productos = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] p = linea.split(",");
                productos.add(new Producto(
                        p[0],
                        p[1],
                        Double.parseDouble(p[2]),
                        Integer.parseInt(p[3])
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return productos;
    }

    public static void guardar(String ruta, List<Producto> productos) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ruta))) {
            for (Producto p : productos) {
                pw.println(p.getCodigo() + "," + p.getNombre() + "," + p.getPrecio() + "," + p.getStock());
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
}

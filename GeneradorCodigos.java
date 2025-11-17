public class GeneradorCodigos {

    public static void generarCodigos(String caracteres, int longitud) {
        backtrack("", caracteres, longitud);
    }

    private static void backtrack(String actual, String caracteres, int longitud) {
        if (actual.length() == longitud) {
            System.out.println(actual);
            return;
        }

        for (int i = 0; i < caracteres.length(); i++) {
            backtrack(actual + caracteres.charAt(i), caracteres, longitud);
        }
    }
}

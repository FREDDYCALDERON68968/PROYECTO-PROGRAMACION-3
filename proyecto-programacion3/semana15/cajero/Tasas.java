import java.io.IOException;
public class Tasas {

    static double cargarTasa(String a) throws IOException {
        if (!a.endsWith(".csv")) {
            throw new IOException("Formato no soportado: " + a);
        
        }return 0.05;
    }

    public static void main(String[] x) {
        for (String a : new String[]{"tasas.csv", "tasas.pdf"})try {
            System.out.println(a + " -> tasa " + cargarTasa(a));
        } catch (IOException e) {
            System.out.println("Error de lectura: " + e.getMessage());
        }
    }
}

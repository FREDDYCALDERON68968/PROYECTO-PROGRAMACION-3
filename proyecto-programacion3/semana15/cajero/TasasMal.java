import java.io.IOException;
public class TasasMal {
    static double cargarTasa(String a) throws IOException {
        if (!a.endsWith(".csv")) {
            throw new IOException("Formato no soportado: " + a);
        
        }return .05;
    }
    public static void main(String[] x) {
        System.out.println(cargarTasa("tasas.pdf"));
    }
}

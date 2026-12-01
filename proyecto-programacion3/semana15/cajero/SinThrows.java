import java.io.IOException;

public class SinThrows {

    static double cargarTasa(String a) {
        if (!a.endsWith(".csv")) {
            throw new IOException("Formato no soportado: " + a);
        
        }return .05;
    }
}

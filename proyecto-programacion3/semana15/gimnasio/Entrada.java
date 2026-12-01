import javax.swing.JOptionPane;
public class Entrada {
    static int validarEntero(String t, int min, int max) {
        int v = Integer.parseInt(t.trim());
        if (v < min || v > max) {
            throw new IllegalArgumentException("Debe estar entre " + min + " y " + max);
        }return v;
    }
    static int leerEntero(String msg, int min, int max) {
        while (true) {
            String t = JOptionPane.showInputDialog(msg);
            if (t == null) {
                throw new IllegalStateException("Operacion cancelada");            
            }try {
                return validarEntero(t, min, max);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Escriba solo numeros", "Dato invalido", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(null, e.getMessage(), "Fuera de rango", JOptionPane.WARNING_MESSAGE);
            }
        }
    }
}

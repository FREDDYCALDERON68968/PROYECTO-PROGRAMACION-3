import java.awt.Font;
import javax.swing.*;
public class EjDiseno {
    static void diseno1() {
        JOptionPane.showMessageDialog(null, "<html>Horario de atencion:<br>lunes a viernes, 8:00 a 16:00</html>", "Aviso importante", JOptionPane.WARNING_MESSAGE);
    }
    static void diseno2() {
        int r = JOptionPane.showConfirmDialog(null, "Desea salir del cajero?", "Salir", JOptionPane.YES_NO_CANCEL_OPTION);
        String t = r == JOptionPane.YES_OPTION ? "Hasta pronto" : r == JOptionPane.NO_OPTION ? "Continuemos" : "Operacion cancelada";
        JOptionPane.showMessageDialog(null, t);
    }
    static void diseno3() {
        String[] o = {"Consultar saldo", "Depositar", "Salir"};
        int i = JOptionPane.showOptionDialog(null, "Seleccione una operacion", "Menu principal", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, o, o[0]);
        if (i == JOptionPane.CLOSED_OPTION) {
            JOptionPane.showMessageDialog(null, "Ventana cerrada"); 
        }else {
            JOptionPane.showMessageDialog(null, "Opcion: " + o[i]);

        }}
    static void diseno4() {
        UIManager.put("OptionPane.messageFont", new Font("SansSerif", Font.PLAIN, 18));
        String[] p = {"6 meses", "12 meses", "24 meses"};
        Object v = JOptionPane.showInputDialog(null, "Plazo del credito:", "Credito", JOptionPane.QUESTION_MESSAGE, null, p, p[1]);
        JOptionPane.showMessageDialog(null, v == null ? "Sin seleccion" : "Plazo elegido: " + v);
    }
    public static void main(String[] x) {
        diseno1();
        diseno2();
        diseno3();
        diseno4();
    }
}

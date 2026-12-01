import javax.swing.JOptionPane;
public class MenuCajero {

    public static void main(String[] x) {
        Cuenta c = new Cuenta("Ana", 100);
        String[] o = {"Depositar", "Retirar", "Saldo", "Salir"};
        int op;
        do {
            op = JOptionPane.showOptionDialog(null, "Que desea hacer?", "Cajero", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, o, o[0]);
            try {
                if (op == 0 || op == 1) {
                    String t = JOptionPane.showInputDialog("Monto:");
                    if (t == null) {
                        continue;
                    
                    }int m = DepositoGUI.leerMonto(t);
                    if (op == 0) {
                        c.depositar(m); 
                    }else {
                        c.retirar(m);
                    
                    }JOptionPane.showMessageDialog(null, "Listo. Saldo: $" + c.getSaldo());
                } else if (op == 2) {
                    JOptionPane.showMessageDialog(null, "Saldo: $" + c.getSaldo());
            
                }} catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Escriba solo numeros", "Dato invalido", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException | IllegalStateException e) {
                JOptionPane.showMessageDialog(null, e.getMessage(), "Operacion rechazada", JOptionPane.WARNING_MESSAGE);
            }
        } while (op != 3 && op != JOptionPane.CLOSED_OPTION);
    }
}

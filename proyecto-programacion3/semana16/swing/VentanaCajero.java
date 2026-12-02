import java.awt.*;
import javax.swing.*;

public class VentanaCajero extends JFrame {
    private Cuenta cuenta;
    private JLabel lblSaldo = new JLabel();
    private JTextField txtMonto = new JTextField();
    private JButton btnDepositar = new JButton("Depositar"), btnRetirar = new JButton("Retirar");

    public VentanaCajero(Cuenta cuenta) {
        super("Cajero - " + cuenta.getTitular());
        this.cuenta = cuenta;
        JPanel p = new JPanel(new GridLayout(3, 2, 10, 10));
        p.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        lblSaldo.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblSaldo.setForeground(new Color(0x1E7A46));
        p.add(new JLabel("Saldo actual:"));
        p.add(lblSaldo);
        p.add(new JLabel("Monto:"));
        p.add(txtMonto);
        p.add(btnDepositar);
        p.add(btnRetirar);
        add(p);
        btnDepositar.addActionListener(e -> depositar());
        btnRetirar.addActionListener(e -> retirar());
        actualizarSaldo();
        setSize(340, 170);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private int leerMonto() {
        return Integer.parseInt(txtMonto.getText().trim());
    }

    private void depositar() {
        try {
            cuenta.depositar(leerMonto());
            actualizarSaldo();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Escriba solo numeros", "Dato invalido", JOptionPane.ERROR_MESSAGE);
        } catch (MontoInvalidoException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Monto invalido", JOptionPane.WARNING_MESSAGE);
        } finally {
            limpiar();
        }
    }

    private void retirar() {
        try {
            cuenta.retirar(leerMonto());
            actualizarSaldo();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Escriba solo numeros", "Dato invalido", JOptionPane.ERROR_MESSAGE);
        } catch (SaldoInsuficienteException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage() + ". Faltan $" + ex.getFaltante(), "Saldo insuficiente",
                    JOptionPane.WARNING_MESSAGE);
        } catch (MontoInvalidoException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Monto invalido", JOptionPane.WARNING_MESSAGE);
        } finally {
            limpiar();
        }
    }

    private void actualizarSaldo() {
        lblSaldo.setText("$" + cuenta.getSaldo());
    }

    private void limpiar() {
        txtMonto.setText("");
        txtMonto.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaCajero(new Cuenta("Ana", 100)).setVisible(true));
    }
}
import java.awt.*;
import javax.swing.*;
public class Disenos {
    static JFrame flow() {
        JFrame f = new JFrame("FlowLayout");
        f.setLayout(new FlowLayout());
        for (String t : new String[] { "Uno", "Dos", "Tres", "Cuatro", "Cinco" })
            f.add(new JButton(t));
        f.setSize(300, 120);
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        return f;
    }
    static JFrame border() {
        JFrame f = new JFrame("BorderLayout");
        f.setLayout(new BorderLayout());
        f.add(new JButton("NORTH"), BorderLayout.NORTH);
        f.add(new JButton("SOUTH"), BorderLayout.SOUTH);
        f.add(new JButton("WEST"), BorderLayout.WEST);
        f.add(new JButton("EAST"), BorderLayout.EAST);
        f.add(new JButton("CENTER"), BorderLayout.CENTER);
        f.setSize(320, 180);
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        return f;
    }

    static JFrame grid() {
        JFrame f = new JFrame("GridLayout");
        f.setLayout(new GridLayout(2, 3, 5, 5));
        for (int i = 1; i <= 6; i++)
            f.add(new JButton("Celda " + i));
        f.setSize(320, 140);
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        return f;
    }

    static JFrame absoluto() {
        JFrame f = new JFrame("Posiciones fijas");
        f.setLayout(null);
        JLabel l = new JLabel("Monto:");
        l.setBounds(20, 20, 60, 25);
        JTextField t = new JTextField();
        t.setBounds(90, 20, 150, 25);
        JButton b = new JButton("Aceptar");
        b.setBounds(90, 60, 150, 30);
        f.add(l);
        f.add(t);
        f.add(b);
        f.setSize(290, 150);
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        return f;
    }

    static JFrame estilos() {
        JFrame f = new JFrame("Atributos");
        f.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        f.getContentPane().setBackground(new Color(0xF3F6FA));
        JLabel l = new JLabel("Cooperativa UPED");
        l.setFont(new Font("SansSerif", Font.BOLD, 20));
        l.setForeground(new Color(0x0B3D6E));
        JTextField t = new JTextField("150", 8);
        t.setFont(new Font("Monospaced", Font.PLAIN, 16));
        t.setHorizontalAlignment(JTextField.RIGHT);
        JButton b = new JButton("Confirmar");
        b.setBackground(new Color(0xF2A900));
        b.setPreferredSize(new Dimension(130, 36));
        b.setToolTipText("Confirma la operacion");
        f.add(l);
        f.add(t);
        f.add(b);
        f.setSize(300, 140);
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        return f;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            flow().setVisible(true);
            border().setVisible(true);
            grid().setVisible(true);
            absoluto().setVisible(true);
            estilos().setVisible(true);
        });
    }
}
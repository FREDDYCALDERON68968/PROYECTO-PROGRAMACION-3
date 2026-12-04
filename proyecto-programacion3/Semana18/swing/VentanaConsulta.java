import javax.swing.*;
import java.awt.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.ExecutionException;
public class VentanaConsulta extends JFrame {
    private static final String URL = "http://localhost:8080/socios";
    private final JButton btnConsultar = new JButton("Consultar socios");
    private final JLabel lblEstado = new JLabel("Listo para consultar");
    private final JTextArea areaDatos = new JTextArea(10, 36);

    public VentanaConsulta() {
        super("Consulta al servidor");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
        JPanel superior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        superior.add(btnConsultar);
        superior.add(lblEstado);
        add(superior, BorderLayout.NORTH);
        areaDatos.setEditable(false);
        add(new JScrollPane(areaDatos), BorderLayout.CENTER);
        btnConsultar.addActionListener(e -> consultar());
        pack();
        setLocationRelativeTo(null);
    }

    private void consultar() {
        btnConsultar.setEnabled(false);
        lblEstado.setText("Consultando...");
        areaDatos.setText("");
        SwingWorker<String, Void> trabajador = new SwingWorker<>() {
            @Override
            protected String doInBackground() throws Exception {
                HttpClient cliente = HttpClient.newHttpClient();
                HttpRequest peticion =
                    HttpRequest.newBuilder(URI.create(URL)).build();
                HttpResponse<String> respuesta =
                    cliente.send(peticion, HttpResponse.BodyHandlers.ofString());
                return respuesta.body();
            }

            @Override
            protected void done() {
                try {
                    String json = get();
                    areaDatos.setText(json.replace("}, {", "}\\n{"));
                    lblEstado.setText("Datos recibidos");
                } catch (InterruptedException | ExecutionException ex) {
                    lblEstado.setText("Error");
                    JOptionPane.showMessageDialog(VentanaConsulta.this,
                        "No se pudo conectar con el servidor",
                        "Error de conexion", JOptionPane.ERROR_MESSAGE);
                } finally {
                    btnConsultar.setEnabled(true);
                }
            }
        };
        trabajador.execute();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaConsulta().setVisible(true));
    }
}

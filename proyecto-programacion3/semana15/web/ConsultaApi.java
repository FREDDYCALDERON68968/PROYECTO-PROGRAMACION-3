import java.io.IOException;
import java.net.URI;
import java.net.http.*;
public class ConsultaApi {
    public static void main(String[] x) {
        HttpClient c = HttpClient.newHttpClient();
        HttpRequest q = HttpRequest.newBuilder().uri(URI.create("https://jsonplaceholder.typicode.com/todos/1")).GET().build();
        try {
            HttpResponse<String> r = c.send(q, HttpResponse.BodyHandlers.ofString());
            System.out.println("Codigo: " + r.statusCode());
            System.out.println(r.body());
        } catch (IOException e) {
            System.out.println("Fallo de red: " + e.getClass().getSimpleName());
        } catch (InterruptedException e) {
            System.out.println("Peticion interrumpida");
        }
    }
}

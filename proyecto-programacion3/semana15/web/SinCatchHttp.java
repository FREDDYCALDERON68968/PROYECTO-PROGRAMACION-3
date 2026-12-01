import java.net.URI;
import java.net.http.*;
public class SinCatchHttp {
    public static void main(String[] x) {
        HttpClient c = HttpClient.newHttpClient();
        HttpRequest q = HttpRequest.newBuilder().uri(URI.create("https://jsonplaceholder.typicode.com/todos/1")).GET().build();
        HttpResponse<String> r = c.send(q, HttpResponse.BodyHandlers.ofString());
        System.out.println(r.body());
    }
}

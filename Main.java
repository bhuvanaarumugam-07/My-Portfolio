import com.sun.net.httpserver.*;
import java.net.InetSocketAddress;
import java.nio.file.*;

public class Main {
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(5000), 0);

        // Frontend - index.html ah kaatradhuku
        server.createContext("/", exchange -> {
            byte[] bytes = Files.readAllBytes(Paths.get("index.html"));
            exchange.getResponseHeaders().set("Content-Type", "text/html");
            exchange.sendResponseHeaders(200, bytes.length);
            exchange.getResponseBody().write(bytes);
            exchange.close();
        });

        // Backend - Contact form
        server.createContext("/contact", exchange -> {
            String body = new String(exchange.getRequestBody().readAllBytes());
            System.out.println("New Message: " + body);
            String res = "{\"message\":\"Message received! Thank you\"}";
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, res.length());
            exchange.getResponseBody().write(res.getBytes());
            exchange.close();
        });

        server.setExecutor(null);
        server.start();
        System.out.println("Backend Running on http://127.0.0.1:5000");
    }
}
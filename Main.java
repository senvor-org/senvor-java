import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Main {
    public static void main(String[] args) throws Exception {
        var body = """
            {
              "to": "ada@example.com",
              "from_name": "Acme",
              "from_address": "hi@acme.com",
              "subject": "Welcome to Acme",
              "html": "<p>Hi Ada, thanks for signing up!</p>",
              "text": "Hi Ada, thanks for signing up!"
            }
            """;

        var request = HttpRequest.newBuilder(URI.create("https://app.usesenvor.com/api/transactional"))
            .header("Authorization", "Bearer " + System.getenv("SENVOR_API_KEY"))
            .header("Content-Type", "application/json")
            .header("Idempotency-Key", "welcome/user_123")
            .method("POST", HttpRequest.BodyPublishers.ofString(body))
            .build();

        var response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() >= 400) {
            throw new RuntimeException("senvor: " + response.body());
        }
        System.out.println(response.body());
    }
}

package guybrush.zion.core;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

import org.json.JSONObject;

public class LLM {
    private static final String API_URL = "http://localhost:9000/chat/completions";
    private static final Duration TIMEOUT = Duration.ofSeconds(240);
    private final Agent.Config config;
    private final URI uri;
    private final HttpClient client;
    private final boolean trace;

    public LLM(Agent.Config config, String url, boolean trace) {
        this.config = config;
        this.uri = URI.create(API_URL);
        this.trace = trace;
        this.client = HttpClient.newHttpClient();   
    }

    public Message send(Conversation conversation) throws java.io.IOException, InterruptedException {
        var body = new Request(conversation, config).toJson();
        if (trace) {
            System.out.println();
            System.out.println(body);
            System.out.println();
        }
        var request = HttpRequest.newBuilder()
            .uri(uri)
            .timeout(TIMEOUT)
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(body))
            .build();
        var response = client.send(request, HttpResponse.BodyHandlers.ofString());
        var json = new JSONObject(response.body());

        if (trace) {
            System.out.println();
            System.out.println(json);
            System.out.println();
        }

        var choices = json.getJSONArray("choices");
        var choice = choices.getJSONObject(0);
        var message = choice.getJSONObject("message");
        return new Message(
            Roles.fromJson(message.getString("role")),
            message.getString("content")
        );
    }
}

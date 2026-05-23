package guybrush.zion.core;

import org.json.JSONObject;

public class Request {
    private final Conversation conversation;
    private final Agent.Config config;

    public Request(Conversation conversation, Agent.Config config) {
        this.conversation = conversation;
        this.config = config;
    }

    public String toJson() {
        final var json = new JSONObject().put("messages", conversation.toJson());
        if (config.temperature().isPresent()) {
            json.put("temperature", config.temperature().get());
        }
        if (config.maxTokens().isPresent()) {
            json.put("max_tokens", config.maxTokens().get());
        }
        if (config.frequecyPenalty().isPresent()) {
            json.put("frequency_penalty", config.frequecyPenalty().get());
        }       
        json.put("stream", false);
        return json.toString();
    }
}

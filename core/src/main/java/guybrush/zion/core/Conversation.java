package guybrush.zion.core;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.json.JSONArray;
import org.json.JSONObject;

public class Conversation {
    private final List<Message> messages;

    public Conversation() {
        this(Collections.emptyList());
    }

    public Conversation(List<Message> messages) {
        this.messages = new ArrayList<>();
        this.messages.addAll(messages);
    }

    public void addMessage(Message message) {
        messages.add(message);
    }

    public JSONArray toJson() {
        var json = new JSONArray();
        for(final var message : messages) {
            json.put(message.toJson());
        }
        return json;
    }

    public Message send(LLM llm, String message) throws IOException, InterruptedException{
        this.messages.add(new Message(Roles.USER, message));
        var response = llm.send(this);
        this.messages.add(response);
        return response;
    }

    // TODO: not thread-safe.
    public void clear() {
        List<Message> keep = messages.stream().filter(Message::isSystem).collect(Collectors.toList());
        this.messages.clear();
        this.messages.addAll(keep);
    }
}

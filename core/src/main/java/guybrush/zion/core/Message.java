package guybrush.zion.core;

import org.json.JSONObject;

public class Message {

    private final Roles role;
    private final String content;
    private final JSONObject json;

    public Message(Roles role, String content) {
        this.role = role;
        this.content = content;
        this.json = new JSONObject()
            .put("role", role.toJson())
            .put("content", content);
    }

    public boolean isSystem() {
        return role == Roles.SYSTEM;
    }

    public String content() {
        return content;
    }

    public JSONObject toJson() {
        return json;
    }
}

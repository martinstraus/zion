package guybrush.zion.core;

public enum Roles {
    SYSTEM, USER, ASSISTANT, TOOL, TOOL_CALLS;

    public static Roles fromJson(String json) {
        return valueOf(json.trim().toUpperCase());
    }

    public String toJson() {
        return this.name().toLowerCase();
    }
}

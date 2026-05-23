package guybrush.zion.core;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.Optional;

import org.yaml.snakeyaml.Yaml;

public class Agent {
    public static record Config(Optional<Double> temperature, Optional<Integer> maxTokens,
            Optional<Double> frequecyPenalty) {

    }

    private final String name;
    private final String systemPrompt;
    private final Agent.Config config;

    public Agent(Path file) throws IOException {
        var content = Files.readString(file.toAbsolutePath());
        Map<String, Object> yaml = new Yaml().load(content);
        this.name = (String) yaml.get("name");
        this.systemPrompt = (String) yaml.get("system_prompt");

        
        this.config = new Agent.Config(
                Optional.ofNullable((Double) yaml.getOrDefault("temperature", null)),
                Optional.ofNullable((Integer) yaml.getOrDefault("max_tokens", null)),
                Optional.ofNullable((Double) yaml.getOrDefault("frequency_penalty", null)));
    }

    public String name() {
        return name;
    }

    public Agent.Config config() {
        return config;
    }

    public Conversation newConversation() {
        final var conversation = new Conversation();
        conversation.addMessage(new Message(Roles.SYSTEM, systemPrompt));
        return conversation;
    }
}

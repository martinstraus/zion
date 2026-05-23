package guybrush.zion.cli;

import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Path;
import java.util.Scanner;

import guybrush.zion.core.Agent;
import guybrush.zion.core.Conversation;
import guybrush.zion.core.LLM;
import guybrush.zion.core.Roles;
import picocli.CommandLine;
import picocli.CommandLine.ParseResult;
import picocli.CommandLine.Model.CommandSpec;
import picocli.CommandLine.Model.OptionSpec;

public final class Main {
    private static final String BANNER = """
    ______             
    |__  (_) ___  _ __  
      / /| |/ _ \\| '_ \\
     / /_| | (_) | | | |
    /____| |\\___/|_| |_|
    """;
    public static void main(String[] args) {
        final var spec = CommandSpec.create()
            .mixinStandardHelpOptions(true)
            .addOption(
                OptionSpec.builder("--trace")
                    .paramLabel("TRACE")
                    .type(boolean.class)
                    .description("Trace all LLM calls and responses")
                    .build()
            );
        final var commandLine = new CommandLine(spec);
        commandLine.setExecutionStrategy((ParseResult pr) -> new Main().run(pr));
        int exitCode = commandLine.execute(args);
        System.exit(exitCode);
    }

    public int run(ParseResult pr) {
        Integer helpExitCode = CommandLine.executeHelpRequest(pr);
        if (helpExitCode != null) { return helpExitCode; }

        try {
            final var agent = new Agent(Path.of("./agent.yaml"));
            final var llm = new LLM(agent.config(), "http://localhost:9000", pr.matchedOptionValue("--trace", false));

            final var conversation = agent.newConversation();

            showBanner();
            var out = System.out;
            prompt(out);
            try (var scanner = new Scanner(System.in)) {
                var line = scanner.nextLine().trim();
                while (!isExit(line)) {
                    try {
                        final var response = conversation.send(llm, line);
                        System.out.println();
                        System.out.println(response.content());
                        System.out.println();
                    } catch (IOException | InterruptedException e) {
                        e.printStackTrace(System.err);
                    }
                    prompt(out);
                    line = scanner.nextLine().trim();
                }
            }
            return 0;
        } catch (IOException e) {
            e.printStackTrace(System.err);
            return 1;
        }
    }

    private void showBanner() {
        System.out.println(BANNER);
    }

    private void prompt(PrintStream out) {
        out.print(">>> ");
    }

    private boolean isExit(String line) {
        return line.equalsIgnoreCase("/exit");
    }
}
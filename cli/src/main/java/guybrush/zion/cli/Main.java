package guybrush.zion.cli;

import java.io.PrintStream;
import java.util.Scanner;

public final class Main {
 private static final String BANNER = """
    ______             
   |__  (_) ___  _ __  
     / /| |/ _ \\| '_ \\
    / /_| | (_) | | | |
   /____| |\\___/|_| |_|
 """;

    private Main() {}

    public static void main(String[] args) {
        new Main().run();
    }

    public void run() {
        showBanner();
        var out = System.out;
        prompt(out);
        try (var scanner = new Scanner(System.in)) {
            var line = scanner.nextLine().trim();
            while (!isExit(line)) {
                prompt(out);
                line = scanner.nextLine().trim();
            }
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
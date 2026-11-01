package org.example.cli.Shell;

import java.io.IOException;

import org.example.config.AppConfig;
import org.jline.reader.LineReader;
import org.jline.reader.LineReaderBuilder;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;

public class Shell_Interface {

    Terminal terminal;
    AppConfig userConfig;

    public Shell_Interface(AppConfig userConfig) {
        try {
            terminal = TerminalBuilder.builder().system(true).build();
            this.userConfig = userConfig;
        } catch (IOException e) {

        }

    }

    public void ExecuteShell() {
        try {
            // Create a Line Reader
            LineReader reader = LineReaderBuilder.builder().terminal(this.terminal).build();

            // Main Shell Loop
            while (true) {
                String line = reader.readLine("> ");
                terminal.writer().println(line);
            }

        } catch (Exception e) {

        }

    }
}

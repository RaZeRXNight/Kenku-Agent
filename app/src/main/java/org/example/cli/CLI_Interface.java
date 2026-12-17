package org.example.cli;

import org.example.cli.Commands.ConfigurationCommands;
import org.example.cli.Commands.LLM_Conversation;
import org.example.cli.Commands.RootCommand;

import picocli.CommandLine;

public class CLI_Interface {
  private CommandLine rootCommandLine = new CommandLine(new RootCommand());
  private String[] args;

  public CLI_Interface(String[] args) throws Exception {
    if (args == null || args.length == 0) {
      rootCommandLine.usage(System.out);
      throw new Exception("No Arguments Passed");
    }

    this.args = args;
    rootCommandLine = new CommandLine(new RootCommand());
    registerCommands();
  }

  private int registerCommands() {
    try {
      // LLM Interactions
      rootCommandLine.addSubcommand(new LLM_Conversation());

      // Configuration CRUD operations
      rootCommandLine.addSubcommand(new ConfigurationCommands());

      return 0;
    } catch (Exception e) {
      e.printStackTrace();
      return 1;
    }
  }

  public int exec() {
    try {
      return rootCommandLine.execute(args);
    } catch (Exception e) {
      e.printStackTrace();
      return 1;
    }
  }

}

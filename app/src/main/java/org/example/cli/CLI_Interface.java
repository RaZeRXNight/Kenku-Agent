package org.example.cli;

import java.util.HashMap;
import java.util.Map;

import org.example.cli.Commands.LLM_Conversation;
import org.example.cli.Commands.RootCommand;

import picocli.CommandLine;
import picocli.CommandLine.Command;

public class CLI_Interface {
  Map<String, Command> CommandList = new HashMap<String, Command>();
  private CommandLine rootCommandLine = new CommandLine(new RootCommand());
  private String[] args;

  public CLI_Interface(String[] args) throws Exception {
    if (args == null || args.length == 0) {
      throw new Exception("No Arguments Passed");
    }

    this.args = args;

    try {
      // LLM Interactions
      rootCommandLine.addSubcommand(new LLM_Conversation());

    } catch (Exception e) {
      e.printStackTrace();
    }

  }

  public int exec() {
    try {
      rootCommandLine.execute(args);
    } catch (Exception e) {
      e.printStackTrace();
    }
    return 1;
  }

}

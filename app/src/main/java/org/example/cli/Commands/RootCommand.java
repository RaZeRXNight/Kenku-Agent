
package org.example.cli.Commands;

import java.util.concurrent.Callable;

import picocli.CommandLine.Command;

/**
 * LLM_Conversation
 */
@Command(name = "", mixinStandardHelpOptions = true, version = "", description = "")
public class RootCommand implements Callable<Integer> {

  public Integer call() throws Exception {
    return 0;
  }
}


package org.example.cli.Commands;

import java.util.concurrent.Callable;

import org.example.config.AppConfig;
import org.example.config.ConfigClass;
import org.example.core.Local_Interfaces.Llama_CPP_Interface;

import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

/**
 * LLM_Conversation
 */
@Command(name = "Conversation", mixinStandardHelpOptions = true, version = "Conversation 0.1", description = "Initiate a Conversation with an llm.")
public class LLM_Conversation implements Callable<Integer> {

  @Parameters(index = "0", description = "The Message that the user wants to start with.")
  private String message;

  public Integer call() throws Exception {
    ConfigClass UserConfig = new AppConfig().getConfig();
//     // String host = UserConfig.getProviderURL();
//     // String port = UserConfig.getProviderPort();
//     // String model = UserConfig.getProviderModel();
//     Boolean streaming = UserConfig.getProviderStreaming();
//
//     Llama_CPP_Interface ollama = new Llama_CPP_Interface(host, port, model,
//         streaming);
//     ollama.generateResponse(message);
    System.out.println("FEATURE NOT IMPLEMENTED YET...");
    return 0;
  }
}

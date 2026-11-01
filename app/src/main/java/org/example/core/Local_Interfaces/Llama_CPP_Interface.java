package org.example.core.Local_Interfaces;

import java.net.ConnectException;
import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;

import org.example.core.LLM_Interface;

import com.fasterxml.jackson.core.JsonProcessingException;

/**
 * Ollama_Interface
 */
public class Llama_CPP_Interface extends LLM_Interface {
  private String path = "/v1/chat/completions";

  public Llama_CPP_Interface(String url, String port, String model, boolean stream) {
    super(url, port, model, stream);
    fullURL += path;
  }

  public Llama_CPP_Interface(String url, String model, boolean stream) {
    super(url, "", model, stream);
    fullURL += path;
  }

  /**
   * (non-Javadoc)
   * 
   * @see org.example.core.LLM_Interface#generateResponse(java.lang.String)
   */
  public void generateResponse(String message) {
    appendMessage("User", message);

    try {
      String body = createRequestBody();

      // Build the Client
      HttpRequest req = HttpRequest.newBuilder().uri(URI.create(fullURL))
          .headers("Content-Type", "application/json", "User-Agent", "Kenku Agent")
          .POST(BodyPublishers.ofString(body))
          .build();

      // Currently Sequential and Blocking
      HttpResponse<String> response = client.send(req, BodyHandlers.ofString());
      System.out.println(parseLLMResponse(response));

    } catch (JsonProcessingException e) {
      System.out.println("Unable to serialize request: " + e.getMessage());
    } catch (ConnectException e) {
      System.out.println(e.getMessage());
    } catch (Exception e) {
      System.out.println("Unable to Connect");
      System.out.println(e);
    }
  }

}

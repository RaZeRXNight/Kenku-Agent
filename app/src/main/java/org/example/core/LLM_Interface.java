package org.example.core;

import java.net.ConnectException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.ArrayList;
import java.util.List;

import org.example.core.Types.LLMResponseMessage;
import org.example.core.Types.Message;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * LLM_Interface
 */
public abstract class LLM_Interface {
  protected static final ObjectMapper myMapper = new ObjectMapper();

  protected String url;
  protected String port;
  protected String path;
  protected String model;

  protected Boolean stream;
  protected ArrayList<Message> messages;
  protected String systemPrompt;
  protected String fullURL;
  protected HttpClient client = HttpClient.newHttpClient();

  protected record ChatRequest(String model, List<Message> messages, Boolean stream) {
  }

  protected void appendMessage(String Role, String Content) {
    if (Role.strip().length() == 0) {
    }
    Message newMessage = new Message(Role.toLowerCase(), Content);
    messages.add(newMessage);
  }

  /**
   * Constructor
   * 
   * @param url
   * @param port
   * @param model
   * @param stream
   */
  public LLM_Interface(String url, String port, String model, boolean stream) {
    this.messages = new ArrayList<Message>();
    this.url = url;
    this.port = port;
    this.model = model;
    this.stream = stream;

    fullURL = getFullURL();
  }

  private String getFullURL() {
    String portNum = (port != null) ? ":" + port : "";
    return url + portNum;
  }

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

  protected String parseLLMResponse(HttpResponse<String> response) throws Exception {
    String output = "";
    for (String line : response.body().split("\\R")) {
      if (!line.startsWith("data:")) {
        continue;
      }

      String json = line.substring("data:".length()).strip();

      if (json.equals("[DONE]")) {
        output += "\n";
        break;
      }
      if (json.isEmpty()) {
        continue;
      }

      LLMResponseMessage chunk = myMapper.readValue(json, LLMResponseMessage.class);

      if (chunk.choices() != null) {
        for (LLMResponseMessage.Choice choice : chunk.choices()) {
          if (choice.delta() != null && choice.delta().content() != null) {
            output += choice.delta().content();
          }
        }
      }
    }

    return output;

  }

  protected String createRequestBody() throws JsonProcessingException {
    return myMapper.writeValueAsString(new ChatRequest(model, messages, stream));
  }

}

package org.example.core;

import java.net.http.HttpResponse;
import java.util.ArrayList;

import org.example.core.Types.Message;

class LLMResponse {

}

/**
 * LLM_Interface
 */
public abstract class LLM_Interface {
  protected String url;
  protected String port;
  protected String path;
  protected String model;

  protected Boolean stream;
  protected ArrayList<Message> messages;
  protected String systemPrompt;
  protected String fullURL;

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
  }

  public void generateResponse(String message) {
  }

  protected void parseResponse(HttpResponse<String> response) {
  }

}

package org.example.core.Cloud_Interfaces;

import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;

import org.example.core.*;

/**
 * cloud_interface
 */
public class cloud_interface extends LLM_Interface {
  private String apiKey;

  /**
   * @param url
   * @param port
   * @param model
   * @param apiKey
   * @param stream
   */
  public cloud_interface(String url, String port, String model, String apiKey, boolean stream) {
    super(url, port, model, stream);
    this.apiKey = apiKey;
  }

  public cloud_interface(String url, String model, String apiKey, boolean stream) {
    super(url, "", model, stream);
    this.apiKey = apiKey;
  }

  @Override
  public void generateResponse(String message) {
    super.generateResponse(message);

    try {
      String body = createRequestBody();
      HttpRequest req = HttpRequest.newBuilder().uri(URI.create(fullURL)).POST(BodyPublishers.ofString(body))
          .header("Authorization", String.format("Bearer %s", apiKey))
          .header("Content-Type", "application/json")
          .build();

      HttpResponse<String> response = client.send(req, BodyHandlers.ofString());
      System.out.println(parseLLMResponse(response));

    } catch (Exception e) {
      // TODO: handle exception
    }
  }

}

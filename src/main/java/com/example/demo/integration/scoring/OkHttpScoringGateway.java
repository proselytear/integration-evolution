package com.example.demo.integration.scoring;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class OkHttpScoringGateway implements ScoringGateway {

  private final OkHttpClient client;
  private final String baseUrl;

  public OkHttpScoringGateway(OkHttpClient scoringOkHttp, @Value("${providers.scoring.base-url}") String baseUrl) {
    this.client = scoringOkHttp;
    this.baseUrl = baseUrl;
  }

  @Override
  public ScoreDto getScore(long userId, long delayMs, boolean fail) {
    String url = baseUrl + "/api/score/" + userId + "?delayMs=" + delayMs + "&fail=" + fail;

    Request req = new Request.Builder()
        .url(url)
        // correlation id забыли (типично)
        .build();

    IOException last = null;
    for (int i = 0; i < 2; i++) {
      try (Response resp = client.newCall(req).execute()) {
        if (!resp.isSuccessful()) {
          throw new IOException("scoring http " + resp.code());
        }
        String json = resp.body().string();
        int score = extractInt(json, "score");
        return new ScoreDto(userId, score);
      } catch (IOException ex) {
        last = ex;
      }
    }
    throw new RuntimeException("Scoring call failed after retry", last);
  }

  private static int extractInt(String json, String field) {
    int idx = json.indexOf("\"" + field + "\"");
    if (idx < 0) return 0;
    int colon = json.indexOf(":", idx);
    int comma = json.indexOf(",", colon);
    int end = (comma < 0) ? json.indexOf("}", colon) : comma;
    return Integer.parseInt(json.substring(colon + 1, end).trim());
  }
}

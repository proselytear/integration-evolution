package com.example.demo.config;

import okhttp3.OkHttpClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;

@Configuration
public class ClientsConfig {

  @Bean
  public RestTemplate profileRestTemplate(
      @Value("${providers.profile.connect-timeout-ms}") int connectTimeoutMs,
      @Value("${providers.profile.read-timeout-ms}") int readTimeoutMs
  ) {
    var f = new SimpleClientHttpRequestFactory();
    f.setConnectTimeout(connectTimeoutMs);
    f.setReadTimeout(readTimeoutMs);
    return new RestTemplate(f);
  }

  @Bean
  public OkHttpClient scoringOkHttp(
      @Value("${providers.scoring.connect-timeout-ms}") int connectTimeoutMs,
      @Value("${providers.scoring.read-timeout-ms}") int readTimeoutMs
  ) {
    return new OkHttpClient.Builder()
        .connectTimeout(Duration.ofMillis(connectTimeoutMs))
        .readTimeout(Duration.ofMillis(readTimeoutMs))
        .retryOnConnectionFailure(true)
        .build();
  }
}

package com.example.demo.integration.profile;

import com.example.demo.infra.Correlation;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class ProfileGatewayImpl implements ProfileGateway {

  private final RestTemplate rt;
  private final String baseUrl;

  public ProfileGatewayImpl(RestTemplate profileRestTemplate, @Value("${providers.profile.base-url}") String baseUrl) {
    this.rt = profileRestTemplate;
    this.baseUrl = baseUrl;
  }

  @Override
  public ProfileDto getProfile(long userId, long delayMs, boolean fail) {
    String url = baseUrl + "/api/users/" + userId + "?delayMs=" + delayMs + "&fail=" + fail;

    var headers = new org.springframework.http.HttpHeaders();
    headers.set(Correlation.HEADER, MDC.get(Correlation.MDC_KEY));

    var entity = new org.springframework.http.HttpEntity<Void>(headers);
    var resp = rt.exchange(url, org.springframework.http.HttpMethod.GET, entity, Map.class);

    Map body = resp.getBody();
    return new ProfileDto(userId, String.valueOf(body.get("fullName")), String.valueOf(body.get("status")));
  }
}

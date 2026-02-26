package com.example.demo.application;

import com.example.demo.api.dto.CallResult;
import com.example.demo.api.dto.DiagnosticsResponse;
import com.example.demo.integration.profile.ProfileGateway;
import com.example.demo.integration.scoring.ScoringGateway;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DiagnosticsService {

  private final ProfileGateway profile;
  private final ScoringGateway scoring;

  public DiagnosticsService(ProfileGateway profile, ScoringGateway scoring) {
    this.profile = profile;
    this.scoring = scoring;
  }

  public DiagnosticsResponse run(String corr, long userId, long profileDelayMs, long scoringDelayMs, boolean profileFail, boolean scoringFail) {
    List<CallResult> calls = new ArrayList<>();

    try { calls.add(CallResult.ok("profile(RestTemplate)", profile.getProfile(userId, profileDelayMs, profileFail))); }
    catch (Exception ex) { calls.add(CallResult.error("profile(RestTemplate)", ex)); }

    try { calls.add(CallResult.ok("scoring(OkHttp)", scoring.getScore(userId, scoringDelayMs, scoringFail))); }
    catch (Exception ex) { calls.add(CallResult.error("scoring(OkHttp)", ex)); }

    return new DiagnosticsResponse(corr, userId, calls);
  }
}

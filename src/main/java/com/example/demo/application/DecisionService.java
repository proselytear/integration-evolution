package com.example.demo.application;

import com.example.demo.api.dto.DecisionResponse;
import com.example.demo.integration.profile.ProfileGateway;
import com.example.demo.integration.scoring.ScoringGateway;
import org.springframework.stereotype.Service;

@Service
public class DecisionService {

  private final ProfileGateway profile;
  private final ScoringGateway scoring;

  public DecisionService(ProfileGateway profile, ScoringGateway scoring) {
    this.profile = profile;
    this.scoring = scoring;
  }

  public DecisionResponse decide(long userId) {
    var p = profile.getProfile(userId, 120, false);
    var s = scoring.getScore(userId, 120, false);

    String decision = (s.score() > 700 || !"OK".equals(p.status())) ? "REJECT" : "APPROVE";
    return new DecisionResponse(userId, p.fullName(), p.status(), s.score(), decision);
  }
}

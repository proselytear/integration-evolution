package com.example.demo.api;

import com.example.demo.api.dto.DecisionResponse;
import com.example.demo.api.dto.DiagnosticsResponse;
import com.example.demo.application.DecisionService;
import com.example.demo.application.DiagnosticsService;
import com.example.demo.infra.Correlation;
import org.slf4j.MDC;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/decision")
public class DecisionController {

  private final DecisionService decisionService;
  private final DiagnosticsService diagnosticsService;

  public DecisionController(DecisionService decisionService, DiagnosticsService diagnosticsService) {
    this.decisionService = decisionService;
    this.diagnosticsService = diagnosticsService;
  }

  @GetMapping("/{userId}")
  public DecisionResponse decide(@PathVariable long userId) {
    return decisionService.decide(userId);
  }

  @GetMapping("/{userId}/diagnostics")
  public DiagnosticsResponse diagnostics(
      @PathVariable long userId,
      @RequestParam(defaultValue = "120") long profileDelayMs,
      @RequestParam(defaultValue = "120") long scoringDelayMs,
      @RequestParam(defaultValue = "false") boolean profileFail,
      @RequestParam(defaultValue = "false") boolean scoringFail
  ) {
    return diagnosticsService.run(MDC.get(Correlation.MDC_KEY), userId, profileDelayMs, scoringDelayMs, profileFail, scoringFail);
  }
}

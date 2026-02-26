package com.example.demo.integration.scoring;

public interface ScoringGateway {
    ScoreDto getScore(long userId, long delayMs, boolean fail);
}

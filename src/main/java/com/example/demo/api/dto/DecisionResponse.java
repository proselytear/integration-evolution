package com.example.demo.api.dto;

public record DecisionResponse(
    long userId,
    String fullName,
    String profileStatus,
    int score,
    String decision
) {}

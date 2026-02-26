package com.example.demo.api.dto;

import java.util.List;

public record DiagnosticsResponse(
    String correlationId,
    long userId,
    List<CallResult> calls
) {}

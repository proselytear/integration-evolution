package com.example.demo.api.dto;

public record CallResult(
    String provider,
    String status,
    String detail
) {
  public static CallResult ok(String provider, Object payload) {
    return new CallResult(provider, "OK", String.valueOf(payload));
  }
  public static CallResult error(String provider, Throwable ex) {
    String msg = ex.getClass().getSimpleName() + ": " + (ex.getMessage() == null ? "" : ex.getMessage());
    return new CallResult(provider, "ERROR", msg);
  }
}

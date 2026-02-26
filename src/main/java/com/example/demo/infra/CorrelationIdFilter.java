package com.example.demo.infra;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Component
public class CorrelationIdFilter extends OncePerRequestFilter {

  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
      throws ServletException, IOException {

    String incoming = request.getHeader(Correlation.HEADER);
    String corr = (incoming == null || incoming.isBlank()) ? UUID.randomUUID().toString() : incoming.trim();

    MDC.put(Correlation.MDC_KEY, corr);
    response.setHeader(Correlation.HEADER, corr);

    try {
      filterChain.doFilter(request, response);
    } finally {
      MDC.remove(Correlation.MDC_KEY);
    }
  }
}

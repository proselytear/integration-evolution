package com.example.demo.integration.profile;

public interface ProfileGateway {
    ProfileDto getProfile(long userId, long delayMs, boolean fail);
}

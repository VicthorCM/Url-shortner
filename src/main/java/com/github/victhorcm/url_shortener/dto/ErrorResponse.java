package com.github.victhorcm.url_shortener.dto;

public record ErrorResponse(
    int status,
    String message,
    long timestamp
) {}

package com.mmed.cloud.monitoring.dto;

public record RestApiResponse<T> (boolean status, String message, T data) {
}

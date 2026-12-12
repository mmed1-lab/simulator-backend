package com.mmed.cloud.monitoring.repository;

import com.mmed.cloud.monitoring.model.Telemetry;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutionException;

public interface TelemetryRepository {

    List<Telemetry> selectAll() throws ExecutionException, InterruptedException;
    Optional<Telemetry> findLatestByDeviceId(String deviceId) throws ExecutionException, InterruptedException;
    List<Telemetry> findLatestDeviceId(String deviceId) throws ExecutionException, InterruptedException;
}

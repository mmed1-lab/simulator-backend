package com.mmed.cloud.monitoring.service;

import com.mmed.cloud.monitoring.model.Device;
import com.mmed.cloud.monitoring.model.Telemetry;

import java.util.List;
import java.util.Optional;

public interface InfrastructureService {

    // Devices
    List<Device> getAllDevices();

    Optional<Device> getDeviceById(String deviceId);

    // Telemetry
    List<Telemetry> getAllTelemetry();

    List<Telemetry> getTelemetryByDeviceId(String deviceId);

    Optional<Telemetry> getLatestTelemetry(String deviceId);
}
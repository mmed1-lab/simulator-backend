package com.mmed.cloud.monitoring.service;

import com.mmed.cloud.monitoring.model.Device;
import com.mmed.cloud.monitoring.model.Telemetry;
import com.mmed.cloud.monitoring.repository.DeviceRepository;
import com.mmed.cloud.monitoring.repository.TelemetryRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutionException;

@Service
public class InfrastructureServiceDefault implements InfrastructureService {

    private final DeviceRepository deviceRepository;
    private final TelemetryRepository telemetryRepository;

    public InfrastructureServiceDefault(
            DeviceRepository deviceRepository,
            TelemetryRepository telemetryRepository) {

        this.deviceRepository = deviceRepository;
        this.telemetryRepository = telemetryRepository;
    }

    @Override
    public List<Device> getAllDevices() {
        try {
            return deviceRepository.selectAll();
        } catch (ExecutionException | InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Error retrieving devices", e);
        }
    }

    @Override
    public Optional<Device> getDeviceById(String deviceId) {
        try {
            return deviceRepository.findById(deviceId);
        } catch (ExecutionException e) {
            throw new RuntimeException("Error retrieving device", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Device retrieval interrupted", e);
        }
    }

    @Override
    public List<Telemetry> getAllTelemetry() {
        try {
            return telemetryRepository.selectAll();
        } catch (ExecutionException e) {
            throw new RuntimeException("Error retrieving telemetry", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Telemetry retrieval interrupted", e);
        }
    }

    @Override
    public List<Telemetry> getTelemetryByDeviceId(String deviceId) {
        try {
            return telemetryRepository.findLatestDeviceId(deviceId);
        } catch (ExecutionException e) {
            throw new RuntimeException("Error retrieving device telemetry", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Telemetry retrieval interrupted", e);
        }
    }

    @Override
    public Optional<Telemetry> getLatestTelemetry(String deviceId) {
        try {
            return telemetryRepository.findLatestByDeviceId(deviceId);
        } catch (ExecutionException e) {
            throw new RuntimeException("Error retrieving latest telemetry", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Telemetry retrieval interrupted", e);
        }
    }
}
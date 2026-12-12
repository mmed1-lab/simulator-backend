package com.mmed.cloud.monitoring.model;

import com.google.cloud.Timestamp;
import com.mmed.cloud.monitoring.enumeration.DeviceStatus;
import com.mmed.cloud.monitoring.enumeration.DeviceType;

public class Telemetry {

    private String id;
    private String deviceId;
    private DeviceType deviceType;

    private double cpuUsage;
    private double ramUsage;
    private double diskUsage;

    private double networkInMbps;
    private double networkOutMbps;

    private Double responseTimeMs;

    private boolean availability;
    private DeviceStatus status;

    private Timestamp timestamp;

    public Telemetry() {}

    public Telemetry(String id, String deviceId, DeviceType deviceType, double cpuUsage, double ramUsage, double diskUsage, double networkInMbps, double networkOutMbps, Double responseTimeMs, boolean availability, DeviceStatus status, Timestamp timestamp) {
        this.id = id;
        this.deviceId = deviceId;
        this.deviceType = deviceType;
        this.cpuUsage = cpuUsage;
        this.ramUsage = ramUsage;
        this.diskUsage = diskUsage;
        this.networkInMbps = networkInMbps;
        this.networkOutMbps = networkOutMbps;
        this.responseTimeMs = responseTimeMs;
        this.availability = availability;
        this.status = status;
        this.timestamp = timestamp;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public DeviceType getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(DeviceType deviceType) {
        this.deviceType = deviceType;
    }

    public double getCpuUsage() {
        return cpuUsage;
    }

    public void setCpuUsage(double cpuUsage) {
        this.cpuUsage = cpuUsage;
    }

    public double getRamUsage() {
        return ramUsage;
    }

    public void setRamUsage(double ramUsage) {
        this.ramUsage = ramUsage;
    }

    public double getDiskUsage() {
        return diskUsage;
    }

    public void setDiskUsage(double diskUsage) {
        this.diskUsage = diskUsage;
    }

    public double getNetworkInMbps() {
        return networkInMbps;
    }

    public void setNetworkInMbps(double networkInMbps) {
        this.networkInMbps = networkInMbps;
    }

    public double getNetworkOutMbps() {
        return networkOutMbps;
    }

    public void setNetworkOutMbps(double networkOutMbps) {
        this.networkOutMbps = networkOutMbps;
    }

    public Double getResponseTimeMs() {
        return responseTimeMs;
    }

    public void setResponseTimeMs(Double responseTimeMs) {
        this.responseTimeMs = responseTimeMs;
    }

    public boolean isAvailability() {
        return availability;
    }

    public void setAvailability(boolean availability) {
        this.availability = availability;
    }

    public DeviceStatus getStatus() {
        return status;
    }

    public void setStatus(DeviceStatus status) {
        this.status = status;
    }

    public Timestamp getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Timestamp timestamp) {
        this.timestamp = timestamp;
    }
}

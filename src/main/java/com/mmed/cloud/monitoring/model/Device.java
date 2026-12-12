package com.mmed.cloud.monitoring.model;

import com.google.cloud.Timestamp;
import com.mmed.cloud.monitoring.enumeration.DeviceStatus;
import com.mmed.cloud.monitoring.enumeration.DeviceType;

public class Device {

    private String id;
    private String name;
    private DeviceType type;
    private DeviceStatus status;
    private Timestamp lastUpdated;

    public Device() {}

    public Device(String id, String name, DeviceType type, DeviceStatus status, Timestamp lastUpdated) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.status = status;
        this.lastUpdated = lastUpdated;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public DeviceType getType() {
        return type;
    }

    public void setType(DeviceType type) {
        this.type = type;
    }

    public DeviceStatus getStatus() {
        return status;
    }

    public void setStatus(DeviceStatus status) {
        this.status = status;
    }

    public Timestamp getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(Timestamp lastUpdated) {
        this.lastUpdated = lastUpdated;
    }
}
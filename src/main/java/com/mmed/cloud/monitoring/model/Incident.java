package com.mmed.cloud.monitoring.model;

import com.google.cloud.Timestamp;
import com.mmed.cloud.monitoring.enumeration.IncidentSeverity;
import com.mmed.cloud.monitoring.enumeration.IncidentStatus;
import com.mmed.cloud.monitoring.enumeration.IncidentType;

public class Incident {

    private String id;
    private String deviceId;
    private IncidentType type;
    private IncidentSeverity severity;
    private String description;
    private IncidentStatus status;
    private Timestamp detectedAt;
    private Timestamp resolvedAt;

    public Incident() {}

    public Incident(String id, String deviceId, IncidentType type, IncidentSeverity severity, String description, IncidentStatus status, Timestamp detectedAt, Timestamp resolvedAt) {
        this.id = id;
        this.deviceId = deviceId;
        this.type = type;
        this.severity = severity;
        this.description = description;
        this.status = status;
        this.detectedAt = detectedAt;
        this.resolvedAt = resolvedAt;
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

    public IncidentType getType() {
        return type;
    }

    public void setType(IncidentType type) {
        this.type = type;
    }

    public IncidentSeverity getSeverity() {
        return severity;
    }

    public void setSeverity(IncidentSeverity severity) {
        this.severity = severity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public IncidentStatus getStatus() {
        return status;
    }

    public void setStatus(IncidentStatus status) {
        this.status = status;
    }

    public Timestamp getDetectedAt() {
        return detectedAt;
    }

    public void setDetectedAt(Timestamp detectedAt) {
        this.detectedAt = detectedAt;
    }

    public Timestamp getResolvedAt() {
        return resolvedAt;
    }

    public void setResolvedAt(Timestamp resolvedAt) {
        this.resolvedAt = resolvedAt;
    }
}
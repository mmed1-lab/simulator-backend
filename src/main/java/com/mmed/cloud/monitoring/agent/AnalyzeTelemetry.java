package com.mmed.cloud.monitoring.agent;

import com.mmed.cloud.monitoring.model.Telemetry;

import java.util.List;

public interface AnalyzeTelemetry {

    String getTelemetryAnalyses(String deviceId);

}


package com.mmed.cloud.monitoring.web;

import com.mmed.cloud.monitoring.agent.AnalyzeTelemetry;
import com.mmed.cloud.monitoring.model.Device;
import com.mmed.cloud.monitoring.model.Telemetry;
import com.mmed.cloud.monitoring.service.InfrastructureService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/infrastructure")
public class MonitoringRestController {

    private final InfrastructureService infrastructureService;
    private final AnalyzeTelemetry analyzeTelemetry;

    public MonitoringRestController(
            InfrastructureService infrastructureService, AnalyzeTelemetry analyzeTelemetry) {
        this.infrastructureService = infrastructureService;
        this.analyzeTelemetry = analyzeTelemetry;
    }

    // GET: Retrieve all devices
    @GetMapping("/devices")
    public ResponseEntity<List<Device>> getAllDevices() {

        List<Device> devices = infrastructureService.getAllDevices();

        return ResponseEntity.ok(devices);
    }

    // GET: Retrieve a device by ID
    @GetMapping("/devices/{id}")
    public ResponseEntity<Device> getDeviceById(
            @PathVariable String id) {

        Optional<Device> device =
                infrastructureService.getDeviceById(id);

        return device
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // GET: Retrieve all telemetry
    @GetMapping("/telemetry")
    public ResponseEntity<List<Telemetry>> getAllTelemetry() {

        List<Telemetry> telemetry =
                infrastructureService.getAllTelemetry();

        return ResponseEntity.ok(telemetry);
    }

    // GET: Retrieve the latest 10 telemetry records for a device
    @GetMapping("/telemetry/device/{id}")
    public ResponseEntity<List<Telemetry>> getTelemetryByDeviceId(
            @PathVariable String id) {

        List<Telemetry> telemetry =
                infrastructureService.getTelemetryByDeviceId(id);

        return ResponseEntity.ok(telemetry);
    }

    // GET: Retrieve the latest telemetry record for a device
    @GetMapping("/telemetry/device/{id}/latest")
    public ResponseEntity<Telemetry> getLatestTelemetry(
            @PathVariable String id) {

        Optional<Telemetry> telemetry =
                infrastructureService.getLatestTelemetry(id);

        return telemetry
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/devices/{id}/analyze")
    public ResponseEntity<?> getAnalyse(@PathVariable("id") String deviceId) {
        String response = analyzeTelemetry.getTelemetryAnalyses(deviceId);

        return ResponseEntity.status(HttpStatus.OK).body(Map.of("report", response));
    }
}

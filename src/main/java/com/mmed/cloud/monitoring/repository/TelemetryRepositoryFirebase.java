package com.mmed.cloud.monitoring.repository;

import com.mmed.cloud.monitoring.model.Telemetry;
import com.google.cloud.firestore.*;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutionException;

@Repository
public class TelemetryRepositoryFirebase implements  TelemetryRepository {

    private final Firestore firestore;

    public TelemetryRepositoryFirebase(Firestore firestore) {
        this.firestore = firestore;
    }

    // Get all telemetry
    public List<Telemetry> selectAll()
            throws ExecutionException, InterruptedException {

        QuerySnapshot snapshot = firestore
                .collection("telemetry")
                .get()
                .get();

        return convertDocuments(snapshot);
    }

    // Get telemetry for a specific device
    public List<Telemetry> findByDeviceId(String deviceId)
            throws ExecutionException, InterruptedException {

        QuerySnapshot snapshot = firestore
                .collection("telemetry")
                .whereEqualTo("deviceId", deviceId)
                .get()
                .get();

        return convertDocuments(snapshot);
    }

    // Get latest telemetry for a specific device
    public Optional<Telemetry> findLatestByDeviceId(String deviceId)
            throws ExecutionException, InterruptedException {

        QuerySnapshot snapshot = firestore
                .collection("telemetry")
                .whereEqualTo("deviceId", deviceId)
                .orderBy("timestamp", Query.Direction.DESCENDING)
                .limit(1)
                .get()
                .get();

        if (snapshot.isEmpty()) {
            return Optional.empty();
        }

        DocumentSnapshot document = snapshot.getDocuments().get(0);

        Telemetry telemetry = document.toObject(Telemetry.class);

        if (telemetry == null) {
            return Optional.empty();
        }

        telemetry.setId(document.getId());

        return Optional.of(telemetry);
    }

    private List<Telemetry> convertDocuments(QuerySnapshot snapshot) {

        List<Telemetry> telemetryList = new ArrayList<>();

        for (DocumentSnapshot document : snapshot.getDocuments()) {

            Telemetry telemetry = document.toObject(Telemetry.class);

            if (telemetry != null) {
                telemetry.setId(document.getId());
                telemetryList.add(telemetry);
            }
        }

        return telemetryList;
    }

    public List<Telemetry> findLatestDeviceId(String deviceId)
            throws ExecutionException, InterruptedException {

        QuerySnapshot snapshot = firestore.collection("telemetry")
                .whereEqualTo("deviceId", deviceId)
                .orderBy("timestamp", Query.Direction.DESCENDING)
                .limit(10)
                .get()
                .get();

        List<Telemetry> telemetryList = new ArrayList<>();

        for (QueryDocumentSnapshot document : snapshot.getDocuments()) {
            Telemetry telemetry = document.toObject(Telemetry.class);
            telemetry.setId(document.getId());

            telemetryList.add(telemetry);
        }

        return telemetryList;
    }
}

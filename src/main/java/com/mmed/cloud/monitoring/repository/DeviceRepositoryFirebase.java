package com.mmed.cloud.monitoring.repository;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;
import com.mmed.cloud.monitoring.model.Device;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Vector;
import java.util.concurrent.ExecutionException;

@Repository
public class DeviceRepositoryFirebase implements DeviceRepository {

    private final Firestore firestore;

    public DeviceRepositoryFirebase(Firestore firestore) {
        this.firestore = firestore;
    }

    // Get all devices
    public List<Device> selectAll()
            throws ExecutionException, InterruptedException {

        QuerySnapshot snapshot = firestore
                .collection("devices")
                .get()
                .get();

        List<Device> devices = new Vector<>();

        for (DocumentSnapshot document : snapshot.getDocuments()) {

            Device device = document.toObject(Device.class);

            if (device != null) {
                device.setId(document.getId());
                devices.add(device);
            }
        }

        return devices;
    }

    // Get device by ID
    public Optional<Device> findById(String id)
            throws ExecutionException, InterruptedException {

        DocumentSnapshot document = firestore
                .collection("devices")
                .document(id)
                .get()
                .get();

        if (!document.exists()) {
            return Optional.empty();
        }

        Device device = document.toObject(Device.class);

        if (device == null) {
            return Optional.empty();
        }

        device.setId(document.getId());

        return Optional.of(device);
    }
}

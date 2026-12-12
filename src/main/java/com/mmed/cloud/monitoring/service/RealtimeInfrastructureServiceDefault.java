
package com.mmed.cloud.monitoring.service;

import com.google.cloud.firestore.*;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class RealtimeInfrastructureServiceDefault implements RealtimeInfrastructureService {

    private final Firestore firestore;
    private final SimpMessagingTemplate messagingTemplate;

    private ListenerRegistration devicesListener;

    private final Map<String, List<ListenerRegistration>>
            deviceListeners = new ConcurrentHashMap<>();

    public RealtimeInfrastructureServiceDefault(
            Firestore firestore,
            SimpMessagingTemplate messagingTemplate) {

        this.firestore = firestore;
        this.messagingTemplate = messagingTemplate;
    }

    // Listen for device changes when Spring starts
    @PostConstruct
    public void listenToDevices() {

        devicesListener = firestore.collection("devices")
                .addSnapshotListener((snapshot, error) -> {

                    if (error != null) {
                        System.err.println(
                                "Device listener error: " + error.getMessage()
                        );
                        return;
                    }

                    if (snapshot == null) return;

                    List<Map<String, Object>> devices = new Vector<>();

                    for (DocumentSnapshot document : snapshot.getDocuments()) {

                        Map<String, Object> device =
                                new HashMap<>(document.getData());

                        device.put("id", document.getId());

                        devices.add(device);
                    }

                    // Push the updated device list to React
                    messagingTemplate.convertAndSend(
                            "/topic/devices",
                            devices
                    );
                });
    }

    @PreDestroy
    public void stopListeners() {

        if (devicesListener != null) {
            devicesListener.remove();
        }

        deviceListeners.values().forEach(list ->
                list.forEach(ListenerRegistration::remove)
        );
    }
}

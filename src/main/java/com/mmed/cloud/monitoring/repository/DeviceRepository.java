package com.mmed.cloud.monitoring.repository;

import com.mmed.cloud.monitoring.model.Device;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutionException;

public interface DeviceRepository {

    List<Device> selectAll() throws ExecutionException, InterruptedException;
    Optional<Device> findById(String id) throws ExecutionException, InterruptedException;

}

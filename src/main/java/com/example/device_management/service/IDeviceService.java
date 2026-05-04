package com.example.device_management.service;

import com.example.device_management.model.Device;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface IDeviceService {
    List<Device> findAll();
    void deleteById(Long id);
    void save(Device device);
}

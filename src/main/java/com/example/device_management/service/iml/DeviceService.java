package com.example.device_management.service.iml;

import com.example.device_management.model.Device;
import com.example.device_management.repository.IDeviceRepository;
import com.example.device_management.service.IDeviceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DeviceService implements IDeviceService {
    private final IDeviceRepository deviceRepository;
    @Override
    public List<Device> findAll() {
        return deviceRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        deviceRepository.deleteById(id);
    }

    @Override
    public void save(Device device) {
        deviceRepository.save(device);
    }
}

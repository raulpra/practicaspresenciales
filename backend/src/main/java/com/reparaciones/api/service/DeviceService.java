package com.reparaciones.api.service;

import com.reparaciones.api.domain.Device;
import com.reparaciones.api.dto.DeviceInDto;
import com.reparaciones.api.dto.DeviceOutDto;
import com.reparaciones.api.exception.DeviceNotFoundException;
import com.reparaciones.api.repository.DeviceRepository;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeviceService {

    @Autowired
    private DeviceRepository deviceRepository;

    @Autowired
    private ModelMapper modelMapper;

    public Device add(Device device) {
        return deviceRepository.save(device);
    }

    public List<DeviceOutDto> findAll() {
        List<Device> devices = deviceRepository.findAll();
        return modelMapper.map(devices, new TypeToken<List<DeviceOutDto>>() {
        }.getType());
    }

    public DeviceOutDto findById(long id) {
        Device device = deviceRepository.findById(id)
                .orElseThrow(() -> new DeviceNotFoundException("Device not found with ID: " + id));
        return modelMapper.map(device, DeviceOutDto.class);
    }

    public DeviceOutDto modify(long id, DeviceInDto deviceInDto) {
        Device existingDevice = deviceRepository.findById(id)
                .orElseThrow(() -> new DeviceNotFoundException("Device not found with ID: " + id));

        modelMapper.map(deviceInDto, existingDevice);
        existingDevice.setId(id); // Ensure ID is preserved

        Device savedDevice = deviceRepository.save(existingDevice);
        return modelMapper.map(savedDevice, DeviceOutDto.class);
    }

    public void delete(long id) {
        Device device = deviceRepository.findById(id)
                .orElseThrow(() -> new DeviceNotFoundException("Device not found with ID: " + id));
        deviceRepository.delete(device);
    }
}

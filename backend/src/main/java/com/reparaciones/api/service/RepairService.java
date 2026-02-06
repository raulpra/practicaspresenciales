package com.reparaciones.api.service;

import com.reparaciones.api.domain.Device;
import com.reparaciones.api.domain.Repair;
import com.reparaciones.api.dto.RepairInDto;
import com.reparaciones.api.dto.RepairOutDto;
import com.reparaciones.api.exception.DeviceNotFoundException;
import com.reparaciones.api.exception.RepairNotFoundException;
import com.reparaciones.api.repository.DeviceRepository;
import com.reparaciones.api.repository.RepairRepository;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RepairService {

    @Autowired
    private RepairRepository repairRepository;

    @Autowired
    private DeviceRepository deviceRepository;

    @Autowired
    private ModelMapper modelMapper;

    public RepairOutDto add(RepairInDto repairInDto) {
        Repair repair = modelMapper.map(repairInDto, Repair.class);

        // Link device
        Device device = deviceRepository.findById(repairInDto.getDeviceId())
                .orElseThrow(
                        () -> new DeviceNotFoundException("Device not found with ID: " + repairInDto.getDeviceId()));
        repair.setDevice(device);

        Repair savedRepair = repairRepository.save(repair);
        return modelMapper.map(savedRepair, RepairOutDto.class);
    }

    public List<RepairOutDto> findAll() {
        List<Repair> repairs = repairRepository.findAll();
        return modelMapper.map(repairs, new TypeToken<List<RepairOutDto>>() {
        }.getType());
    }

    public RepairOutDto findById(long id) {
        Repair repair = repairRepository.findById(id)
                .orElseThrow(() -> new RepairNotFoundException("Repair not found with ID: " + id));
        return modelMapper.map(repair, RepairOutDto.class);
    }

    public RepairOutDto modify(long id, RepairInDto repairInDto) {
        Repair existingRepair = repairRepository.findById(id)
                .orElseThrow(() -> new RepairNotFoundException("Repair not found with ID: " + id));

        modelMapper.map(repairInDto, existingRepair);
        existingRepair.setId(id);

        // Update device connection if changed
        if (existingRepair.getDevice().getId() != repairInDto.getDeviceId()) {
            Device device = deviceRepository.findById(repairInDto.getDeviceId())
                    .orElseThrow(() -> new DeviceNotFoundException(
                            "Device not found with ID: " + repairInDto.getDeviceId()));
            existingRepair.setDevice(device);
        }

        Repair savedRepair = repairRepository.save(existingRepair);
        return modelMapper.map(savedRepair, RepairOutDto.class);
    }

    public void delete(long id) {
        Repair repair = repairRepository.findById(id)
                .orElseThrow(() -> new RepairNotFoundException("Repair not found with ID: " + id));
        repairRepository.delete(repair);
    }
}

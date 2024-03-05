package uis.iot.admin.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import uis.iot.admin.models.Device;

public interface DeviceRepository extends JpaRepository<Device, Long> {
    
}

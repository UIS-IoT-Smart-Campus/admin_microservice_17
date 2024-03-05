package uis.iot.admin.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import uis.iot.admin.models.DeviceModel;

public interface DeviceModelRepository extends JpaRepository<DeviceModel, Long> {
    
}

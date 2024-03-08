package uis.iot.admin.dto.responses;

import java.util.Date;
import java.util.List;

import lombok.Data;
import lombok.NoArgsConstructor;
import uis.iot.admin.models.App;
import uis.iot.admin.models.Device;

@Data
@NoArgsConstructor
public class AppDetail {

    private Long appId;
    private String appName;
    private Date creationDate;
    private List<Device> appDevices;

    public void setEntity(App app){
        this.appId = app.getAppId();
        this.appName = app.getAppName();
        this.creationDate = app.getCreationDate();

        if(app.getAppDevices() != null){
            app.getAppDevices().forEach(device -> {
                Device deviceDetail = new Device();
                deviceDetail.setDeviceId(device.getDeviceId());
                deviceDetail.setDeviceName(device.getDeviceName());
                deviceDetail.setCreationDate(device.getCreationDate());
                appDevices.add(deviceDetail);
            });
        }
    }
    
    
}

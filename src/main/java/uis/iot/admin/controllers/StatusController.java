package uis.iot.admin.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import uis.iot.admin.dto.responses.StatusDetail;

@RestController
@RequestMapping("/status")
public class StatusController {

    @GetMapping
    public StatusDetail getStatus(){
        StatusDetail status = new StatusDetail();
        status.setStatus("200");
        status.setMessage("ADMIN SERVICE IS UP AND RUNNING");
        return status;
    }
    
}

package com.chs.controller;

import com.chs.module.Tracking;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@Service
@RestController


@RequestMapping("/Usertracking")
@CrossOrigin("*")
public class TrackinController {
    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private DiscoveryClient discoveryClient;

    @GetMapping("/TrackingById/{Tracking_id}")
    public Tracking getTrackingDetails(@PathVariable String Tracking_id) {
        String trackingModuleUrl = "http://localhost:9090/";
        ResponseEntity<Tracking> response = restTemplate.getForEntity(
                trackingModuleUrl + "/trackingDetail/getDataById/" + Tracking_id,
                Tracking.class
        );
        return response.getBody();
    }

}

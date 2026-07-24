package com.example.UberLocationService.controller;

import com.example.UberLocationService.dto.DriverLocation;
import com.example.UberLocationService.dto.SaveDriverLocationRequest;
import com.example.UberLocationService.service.LocationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/location")
public class LocationController {

    private final LocationService locationService;

    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }

    @PostMapping("/drivers")
    public ResponseEntity<Boolean> saveDriverLocation(@RequestBody SaveDriverLocationRequest saveDriverLocationRequest) {
        try {
            Boolean response = locationService.saveDriverLocation(saveDriverLocationRequest.getDriverId(), saveDriverLocationRequest.getLatitude(), saveDriverLocationRequest.getLongitude());
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        catch (Exception e) {
            return new ResponseEntity<>(false, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/nearby/drivers")
    public ResponseEntity<List<DriverLocation>> getNearbyDriverLocations(@RequestParam Double latitude, @RequestParam Double longitude) {
        return ResponseEntity.ok(locationService.getNearbyDrivers(latitude, longitude));
    }
}

package com.wayfare.location.controller;

import com.wayfare.location.dto.DriverLocationResponse;
import com.wayfare.location.dto.NearbyDriverRequest;
import com.wayfare.location.dto.SaveDriverLocationRequest;
import com.wayfare.location.service.LocationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/location")
public class LocationController {

    private final LocationService locationService;

    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }

    @PostMapping("/driver/location/update")
    public ResponseEntity<Boolean> saveDriverLocation(@RequestBody SaveDriverLocationRequest saveDriverLocationRequest) {
        try {
            Boolean response = locationService.saveDriverLocation(saveDriverLocationRequest.getDriverId(), saveDriverLocationRequest.getLatitude(), saveDriverLocationRequest.getLongitude());
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        catch (Exception e) {
            return new ResponseEntity<>(false, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/nearby/drivers")
    public ResponseEntity<List<DriverLocationResponse>> getNearbyDriverLocations(@RequestBody NearbyDriverRequest nearbyDriverRequest) {
        try{
            List<DriverLocationResponse> drivers = locationService.getNearbyDrivers(nearbyDriverRequest.getLatitude(), nearbyDriverRequest.getLongitude());
            return new ResponseEntity<>(drivers, HttpStatus.OK);
        }
        catch (Exception e) {
            return new ResponseEntity<>(new ArrayList<>(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}

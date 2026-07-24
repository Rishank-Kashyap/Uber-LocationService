package com.example.UberLocationService.service;

import com.example.UberLocationService.dto.DriverLocation;

import java.util.List;

public  interface LocationService {
    Boolean saveDriverLocation(String driverId, double latitude, double longitude);
    List<DriverLocation> getNearbyDrivers(Double latitude, Double longitude);
}

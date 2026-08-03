package com.wayfare.location.service;

import com.wayfare.location.dto.DriverLocationResponse;

import java.util.List;

public  interface LocationService {
    Boolean saveDriverLocation(String driverId, double latitude, double longitude);
    List<DriverLocationResponse> getNearbyDrivers(Double latitude, Double longitude);
}

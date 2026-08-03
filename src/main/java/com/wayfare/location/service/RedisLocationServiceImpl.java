package com.wayfare.location.service;

import com.wayfare.location.dto.DriverLocationResponse;
import org.springframework.data.geo.*;
import org.springframework.data.redis.connection.RedisGeoCommands;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.domain.geo.GeoReference;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RedisLocationServiceImpl implements LocationService{

    private static final String DRIVER_GEO_KEY = "drivers";

    private static final double SEARCH_RADIUS_KM = 5.0;

    private static final long MAX_RESULTS = 20;

    private final StringRedisTemplate stringRedisTemplate;

    public RedisLocationServiceImpl(StringRedisTemplate stringRedisTemplate) {
        this.stringRedisTemplate = stringRedisTemplate;
    }


    @Override
    public Boolean saveDriverLocation(String driverId, double latitude, double longitude) {
        stringRedisTemplate.opsForGeo()
                .add(DRIVER_GEO_KEY, new RedisGeoCommands.GeoLocation<>(driverId, new Point(longitude, latitude)));

        return true;
    }

    @Override
    public List<DriverLocationResponse> getNearbyDrivers(Double latitude, Double longitude) {

        GeoResults<RedisGeoCommands.GeoLocation<String>> results = stringRedisTemplate.opsForGeo().search(
                DRIVER_GEO_KEY,
                GeoReference.fromCoordinate(new Point(longitude, latitude)),
                new Distance(SEARCH_RADIUS_KM, Metrics.KILOMETERS),
                RedisGeoCommands.GeoSearchCommandArgs.newGeoSearchArgs()
                        .includeCoordinates()
                        .sortAscending()
                        .limit(MAX_RESULTS)
        );

        List<DriverLocationResponse> driverLocations = new ArrayList<>();
        for (GeoResult<RedisGeoCommands.GeoLocation<String>> result : results) {
            Point p = result.getContent().getPoint();
            driverLocations.add(DriverLocationResponse.builder()
                    .driverId(result.getContent().getName())
                    .latitude(p.getY())
                    .longitude(p.getX())
                    .build());
        }
        return driverLocations;

    }
}

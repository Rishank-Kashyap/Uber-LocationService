package com.wayfare.location.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DriverLocationResponse {
    String driverId;
    Double latitude;
    Double longitude;
}

package com.example.UberLocationService.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SaveDriverLocationRequest {
    String driverId;
    Double latitude;
    Double longitude;
}

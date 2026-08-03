package com.wayfare.location.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NearbyDriverRequest {
    Double latitude;
    Double longitude;
}

package com.example.UberLocationService.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NearByDriverRequest {
    Double latitude;
    Double longitude;
}

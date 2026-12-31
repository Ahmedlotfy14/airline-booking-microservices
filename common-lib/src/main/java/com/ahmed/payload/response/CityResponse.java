package com.ahmed.payload.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CityResponse {

    private long id;
    private String name;
    private String countryName;
    private String cityCode;
    private String countryCode;
    private String regionCode;
    private String timeZoneOffset;


}

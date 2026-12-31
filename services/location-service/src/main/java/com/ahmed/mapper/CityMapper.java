package com.ahmed.mapper;

import com.ahmed.model.City;
import com.ahmed.payload.request.CityRequest;
import com.ahmed.payload.response.CityResponse;

public class CityMapper {

    public static City toEntity(CityRequest request){
        if(request == null) return null;

        return City.builder()
                .name(request.getName())
                .cityCode(request.getCityCode())
                .countryCode(request.getCountryCode())
                .countryName(request.getCountryName())
                .regionCode(request.getRegionCode())
                .timeZoneId(request.getTimeZoneOffset())
                .build();
    }

    public static CityResponse toResponse(City city){
        if(city == null) return null;

        return CityResponse.builder()
                .id(city.getId())
                .name(city.getName())
                .cityCode(city.getCityCode())
                .countryCode(city.getCountryCode())
                .countryName(city.getCountryName())
                .regionCode(city.getRegionCode())
                .build();
    }

    public static City UpdateEntity(City city , CityRequest request){
        if(request.getName() != null){
            city.setName(request.getName().trim());
        }
        if(request.getCityCode() != null){
            city.setCityCode(request.getCityCode().toUpperCase().trim());
        }
        if(request.getCountryCode() != null){
            city.setName(request.getCityCode().toUpperCase().trim());
        }
        if(request.getCountryName() != null){
            city.setName(request.getCountryName().trim());
        }
        if(request.getRegionCode() != null){
            city.setName(request.getRegionCode().toUpperCase().trim());
        }
        return city;
    }
}

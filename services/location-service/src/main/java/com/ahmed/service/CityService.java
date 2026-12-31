package com.ahmed.service;

import com.ahmed.payload.request.CityRequest;
import com.ahmed.payload.response.CityResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;



public interface CityService {

     CityResponse createCity(CityRequest request) throws Exception;
     CityResponse getCityById(long id) throws Exception;
     CityResponse updateCity(long id , CityRequest request) throws Exception;
     void deleteCity(long id) throws Exception;
     Page<CityResponse> getAllCities(Pageable pageable);
     Page<CityResponse> searchCities(String keyword ,Pageable pageable);
     Page<CityResponse> getACitiesByCountryCode(String countryCode ,Pageable pageable);
     boolean cityExists(String cityCode);
     boolean validateCityCode(String cityCode);



}


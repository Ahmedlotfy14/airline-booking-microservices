package com.ahmed.service.impl;

import com.ahmed.mapper.CityMapper;
import com.ahmed.model.City;
import com.ahmed.payload.request.CityRequest;
import com.ahmed.payload.response.CityResponse;
import com.ahmed.repository.CityRepository;
import com.ahmed.service.CityService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;



@Service
@RequiredArgsConstructor
public class CityServiceImpl implements CityService {
    private final CityRepository cityRepository;
    @Override
    public Page<CityResponse> getAllCities(Pageable pageable) {
        return cityRepository.findAll(pageable).map(CityMapper::toResponse);
    }

    @Override
    public Page<CityResponse> searchCities(String keyword, Pageable pageable) {
        return cityRepository.searchByKeyword(keyword,pageable).map(CityMapper::toResponse);
    }

    @Override
    public Page<CityResponse> getACitiesByCountryCode(String countryCode, Pageable pageable) {
        return cityRepository.findByCountryCodeIgnoreCase(countryCode,pageable)
                .map(CityMapper::toResponse);
    }

    @Override
    public CityResponse createCity(CityRequest request) throws Exception {
        if (cityRepository.existsByCityCode(request.getCityCode())) {
            throw new Exception("City with given code already exists");
        }

        City city = CityMapper.toEntity(request);
        City result = cityRepository.save(city);
        return CityMapper.toResponse(result);

    }

    @Override
    public CityResponse getCityById(long id) throws Exception {
        City city = cityRepository.findById(id).orElseThrow(
                ()-> new Exception("city doesn't exist with given id"));
        return CityMapper.toResponse(city);
    }

    @Override
    public CityResponse updateCity(long id, CityRequest request) throws Exception {
        City city = cityRepository.findById(id).orElseThrow(
                ()-> new Exception("city doesn;t exist with given id"));
        if(cityRepository.existsByCityCodeAndIdNot(request.getCityCode(),id)){
            throw new Exception("city with given code already exists");
        }
        City updatedCity = cityRepository.save(CityMapper.UpdateEntity(city,request));
        return CityMapper.toResponse(updatedCity);
    }

    @Override
    public void deleteCity(long id) throws Exception {
        City city = cityRepository.findById(id).orElseThrow(
                ()-> new Exception("city doesn;t exist with given id"));
        cityRepository.delete(city);
    }



    @Override
    public boolean cityExists(String cityCode) {
        return cityRepository.existsByCityCode(cityCode);
    }

    @Override
    public boolean validateCityCode(String cityCode) {
        return false;
    }


}

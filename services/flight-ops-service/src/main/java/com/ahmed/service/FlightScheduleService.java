package com.ahmed.service;

import com.ahmed.payload.request.FlightScheduleRequest;
import com.ahmed.payload.response.FlightScheduleResponse;

import java.util.List;

public interface FlightScheduleService {

    // Creating a schedule also creates one flight instance for every operating day in the date range
    FlightScheduleResponse createFlightSchedule(FlightScheduleRequest request);

    FlightScheduleResponse getFlightScheduleById(Long id);

    // DAY 8: this will take a userId and look up the airline with Feign
    List<FlightScheduleResponse> getFlightScheduleByAirline(Long airlineId);

    FlightScheduleResponse updateFlightSchedule(Long id, FlightScheduleRequest request);

    void deleteFlightSchedule(Long id);
}

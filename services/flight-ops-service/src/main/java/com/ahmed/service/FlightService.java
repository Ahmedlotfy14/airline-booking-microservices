package com.ahmed.service;

import com.ahmed.enums.FlightStatus;
import com.ahmed.payload.request.FlightRequest;
import com.ahmed.payload.response.FlightResponse;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.awt.print.Pageable;
import java.util.List;

@Service

public interface FlightService {

    FlightResponse createFlight(long airlineId ,FlightRequest flightRequest) throws Exception;
    Page<FlightResponse> getFlightByAirline(long airlineId, long arrivalAirportId, long departureAirportId, Pageable pageable);
    FlightResponse getFlightById(long id) throws Exception;
    FlightResponse updateFlight(long id, FlightRequest flightRequest) throws Exception;
    void deleteFlight(long airlineId ,long id) throws Exception;
    FlightResponse updateFlightStatus(long id, FlightStatus flightStatus) throws Exception;
}

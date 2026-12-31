package com.ahmed.service.impl;

import com.ahmed.enums.FlightStatus;
import com.ahmed.mapper.FlightMapper;
import com.ahmed.model.Flight;
import com.ahmed.payload.request.FlightRequest;
import com.ahmed.payload.response.AircraftResponse;
import com.ahmed.payload.response.AirlineResponse;
import com.ahmed.payload.response.AirportResponse;
import com.ahmed.payload.response.FlightResponse;
import com.ahmed.repository.FlightRepository;
import com.ahmed.service.FlightService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.awt.print.Pageable;


@Service
@RequiredArgsConstructor
public class FlightServiceImpl implements FlightService {

    private final FlightRepository flightRepository;


    @Override
    public FlightResponse createFlight(long airlineId, FlightRequest flightRequest) throws Exception {
        if(flightRepository.existsByFlightNumber(flightRequest.getFlightNumber())) {
            throw new Exception("flight number already exists");
        }
        Flight flight = FlightMapper.toEntity(flightRequest);
        flight.setAirlineId(airlineId);
        Flight saved =flightRepository.save(flight);
        return convertToResponse(saved);
    }

    @Override
    public Page<FlightResponse> getFlightByAirline(long airlineId, long arrivalAirportId, long departureAirportId, Pageable pageable) {
        return flightRepository.findByAirlineId(airlineId,departureAirportId,arrivalAirportId,pageable)
                .map(this::convertToResponse);
    }


    @Override
    public FlightResponse getFlightById(long id) throws Exception {
        Flight flight = flightRepository.findById(id).orElseThrow(()-> new Exception ("flight with this id not found"));
        return convertToResponse(flight);
    }

    @Override
    public FlightResponse updateFlight(long id, FlightRequest flightRequest) throws Exception {
        Flight existing = flightRepository.findById(id).orElseThrow(()-> new Exception ("flight with this id not found"));
        if(flightRequest.getFlightNumber() != null &&
           flightRepository.existsByFlightNumberAndIdNot(flightRequest.getFlightNumber(), id)) {
            throw new Exception("flight number already exists");
        }
        FlightMapper.updateEntity(flightRequest,existing);
        Flight updated = FlightMapper.toEntity(flightRequest);
        return convertToResponse(updated);

    }

    @Override
    public void deleteFlight(long airlineId ,long id) throws Exception {
        Flight existing = flightRepository.findByAirlineIdAndId(airlineId,id).orElseThrow(()-> new Exception ("flight with this id not found"));
        flightRepository.delete(existing);
    }

    @Override
    public FlightResponse updateFlightStatus(long id, FlightStatus flightStatus) throws Exception {
        Flight existing = flightRepository.findById(id).orElseThrow(()-> new Exception ("flight with this id not found"));
        existing.setFlightStatus(flightStatus);
        Flight updated = flightRepository.save(existing);
        return convertToResponse(updated)   ;
    }

    public FlightResponse convertToResponse(Flight flight) {
        AirlineResponse airlineResponse = AirlineResponse.builder().id(flight.getAirlineId()).build();
        AircraftResponse aircraftResponse = AircraftResponse.builder().id(flight.getAircraftId()).build();
        AirportResponse departureAirport = AirportResponse.builder().id(flight.getDepartureAirportId()).build();
        AirportResponse arrivalAirport = AirportResponse.builder().id(flight.getDestinationAirportId()).build();
        return FlightMapper.toResponse(flight,aircraftResponse,airlineResponse,departureAirport,arrivalAirport);
    }
}

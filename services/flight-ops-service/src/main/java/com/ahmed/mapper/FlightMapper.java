package com.ahmed.mapper;

import com.ahmed.model.Flight;
import com.ahmed.payload.request.FlightRequest;
import com.ahmed.payload.response.AircraftResponse;
import com.ahmed.payload.response.AirlineResponse;
import com.ahmed.payload.response.AirportResponse;
import com.ahmed.payload.response.FlightResponse;

public class FlightMapper {
    public static Flight toEntity(FlightRequest flightRequest) {
        if (flightRequest == null) {
            return null;
        }
        return Flight.builder()
                .flightNumber(flightRequest.getFlightNumber())
                .aircraftId(flightRequest.getAircraftId())
                .airlineId(flightRequest.getAirlineId())
                .departureAirportId(flightRequest.getDepartureAirportId())
                .destinationAirportId(flightRequest.getDestinationAirportId())
                .build();
    }

    public static FlightResponse toResponse(Flight flight , AircraftResponse aircraft
                                                          , AirlineResponse airline
                                                          , AirportResponse departureAirport
                                                          , AirportResponse destinationAirport) {
        if (flight == null) { return null;}
        return FlightResponse.builder()
                .id(flight.getId())
                .flightNumber(flight.getFlightNumber())
                .airline(airline)
                .aircraft(aircraft)
                .departure(departureAirport)
                .destination(destinationAirport)
                .status(flight.getFlightStatus())
                .createdAt(flight.getCreatedAt())
                .updatedAt(flight.getUpdatedAt())
                .build();
    }


        public static void updateEntity(FlightRequest flightRequest, Flight flight) {
        }
}

package com.ahmed.mapper;

import com.ahmed.enums.FlightStatus;
import com.ahmed.model.Flight;
import com.ahmed.model.FlightInstance;
import com.ahmed.payload.request.FlightInstanceRequest;
import com.ahmed.payload.response.AircraftResponse;
import com.ahmed.payload.response.AirlineResponse;
import com.ahmed.payload.response.AirportResponse;
import com.ahmed.payload.response.FlightInstanceResponse;

public class FlightInstanceMapper {

    public static FlightInstance toEntity(FlightInstanceRequest request, Flight flight) {
        if (request == null) return null;
        return FlightInstance.builder()
                .flight(flight)
                .airlineId(request.getAirlineId() != null ? request.getAirlineId() : flight.getAirlineId())
                .scheduleId(request.getScheduleId())
                .departureAirportId(request.getDepartureAirportId() != null ?
                        request.getDepartureAirportId() : flight.getDepartureAirportId())
                .arrivalAirportId(request.getArrivalAirportId() != null ?
                        request.getArrivalAirportId() : flight.getDestinationAirportId())
                .departureDateTime(request.getDepartureDateTime())
                .arrivalDateTime(request.getArrivalDateTime())
                .totalSeats(request.getTotalSeats())
                .availableSeats(request.getAvailableSeats() != null ?
                        request.getAvailableSeats() : request.getTotalSeats())
                .status(request.getStatus() != null ? request.getStatus() : FlightStatus.SCHEDULED)
                .minAdvanceBookingDays(request.getMinAdvanceBookingDays())
                .maxAdvanceBookingDays(request.getMaxAdvanceBookingDays())
                .isActive(request.getIsActive() == null || request.getIsActive())
                .terminal(request.getTerminal())
                .gate(request.getGate())
                .build();
    }

    // Days 3-7: ids only
    public static FlightInstanceResponse toResponse(FlightInstance fi) {
        if (fi == null) return null;
        return FlightInstanceResponse.builder()
                .id(fi.getId())
                .flightId(fi.getFlight() != null ? fi.getFlight().getId() : null)
                .flightNumber(fi.getFlight() != null ? fi.getFlight().getFlightNumber() : null)
                .aircraftId(fi.getFlight() != null ? fi.getFlight().getAircraftId() : null)
                .airlineId(fi.getAirlineId())
                .departureAirportId(fi.getDepartureAirportId())
                .arrivalAirportId(fi.getArrivalAirportId())
                .departureDateTime(fi.getDepartureDateTime())
                .arrivalDateTime(fi.getArrivalDateTime())
                .formattedDuration(fi.getFormattedDuration())
                .totalSeats(fi.getTotalSeats())
                .availableSeats(fi.getAvailableSeats())
                .status(fi.getStatus())
                .minAdvanceBookingDays(fi.getMinAdvanceBookingDays())
                .maxAdvanceBookingDays(fi.getMaxAdvanceBookingDays())
                .isActive(fi.getIsActive())
                .terminal(fi.getTerminal())
                .gate(fi.getGate())
                .version(fi.getVersion())
                .build();
    }

    // DAY 8: use this one once the Feign clients are available
    public static FlightInstanceResponse toResponse(FlightInstance fi,
                                                    AircraftResponse aircraft,
                                                    AirlineResponse airline,
                                                    AirportResponse departureAirport,
                                                    AirportResponse arrivalAirport) {
        if (fi == null) return null;
        FlightInstanceResponse response = toResponse(fi);
        response.setAircraftModal(aircraft.getModel());
        response.setAircraftCode(aircraft.getCode());
        response.setAirlineName(airline.getName());
        response.setAirlineLogo(airline.getLogoUrl());
        response.setDepartureAirport(departureAirport);
        response.setArrivalAirport(arrivalAirport);
        return response;
    }

    public static void updateEntity(FlightInstanceRequest request, FlightInstance existing) {
        if (request == null || existing == null) return;
        if (request.getDepartureAirportId() != null) existing.setDepartureAirportId(request.getDepartureAirportId());
        if (request.getArrivalAirportId() != null) existing.setArrivalAirportId(request.getArrivalAirportId());
        if (request.getDepartureDateTime() != null) existing.setDepartureDateTime(request.getDepartureDateTime());
        if (request.getArrivalDateTime() != null) existing.setArrivalDateTime(request.getArrivalDateTime());
        if (request.getTotalSeats() != null) existing.setTotalSeats(request.getTotalSeats());
        if (request.getAvailableSeats() != null) existing.setAvailableSeats(request.getAvailableSeats());
        if (request.getStatus() != null) existing.setStatus(request.getStatus());
        if (request.getMinAdvanceBookingDays() != null) existing.setMinAdvanceBookingDays(request.getMinAdvanceBookingDays());
        if (request.getMaxAdvanceBookingDays() != null) existing.setMaxAdvanceBookingDays(request.getMaxAdvanceBookingDays());
        if (request.getIsActive() != null) existing.setIsActive(request.getIsActive());
        if (request.getTerminal() != null) existing.setTerminal(request.getTerminal());
        if (request.getGate() != null) existing.setGate(request.getGate());
    }
}

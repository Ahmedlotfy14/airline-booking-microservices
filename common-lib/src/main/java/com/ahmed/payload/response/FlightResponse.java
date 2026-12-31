package com.ahmed.payload.response;

import com.ahmed.enums.FlightStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FlightResponse {

    private long id;
    private String flightNumber;
    private AircraftResponse aircraft;
    private AirlineResponse airline;
    private AirportResponse departure;
    private AirportResponse destination;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private FlightStatus status;
    private Instant createdAt;
    private Instant updatedAt;
    private Double lowestPrice;
    private Integer totalAvailableSeats;

}

package com.ahmed.payload.request;

import com.ahmed.enums.FlightStatus;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FlightRequest {

    @NotNull(message = "Flight Number is Required")
    @Size(max = 10)
    private String flightNumber;

    @NotNull(message = "Departure Airport Id is Required")
    private long departureAirportId;

    @NotNull(message = "Destination Airport Id is Required")
    private long destinationAirportId;


    private long airlineId;

    @NotNull(message = "Aircraft Id is Required")
    private long aircraftId;


    private FlightStatus flightStatus;

}

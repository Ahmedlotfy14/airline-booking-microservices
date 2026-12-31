package com.ahmed.controller;

import com.ahmed.enums.FlightStatus;
import com.ahmed.payload.request.FlightRequest;
import com.ahmed.payload.response.FlightResponse;
import com.ahmed.service.FlightService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Pageable;

@RestController
@RequestMapping("/api/flights")
@RequiredArgsConstructor
public class FlightController {
    private final FlightService flightService;

    @PostMapping
    public ResponseEntity<FlightResponse> createFlight(@Valid @RequestBody FlightRequest flightRequest , @RequestHeader ("Airline-Id") long airlineId) throws Exception {
        return ResponseEntity.status(HttpStatus.CREATED).body(flightService.createFlight(airlineId,flightRequest));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FlightResponse> getFlightById(@PathVariable long id) throws Exception {
        return ResponseEntity.ok(flightService.getFlightById(id));
    }

    @GetMapping("/airline")
    public ResponseEntity<Page<FlightResponse>> getAllFlightsByAirline(@RequestHeader ("Airline-Id" )long airlineId,
                                                                       @RequestParam(required = false) long depAirportId,
                                                                       @RequestParam(required = false) long arrAirportId,
                                                                       Pageable pageable) throws Exception
    {
        return ResponseEntity.ok(flightService.getFlightByAirline(airlineId,depAirportId,arrAirportId,pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FlightResponse> updateFlight(@PathVariable long id ,@RequestBody FlightRequest flightRequest )  throws Exception {
        return ResponseEntity.ok(flightService.updateFlight(id,flightRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFlight(@PathVariable long id , @RequestHeader ("Airline-Id" )long airlineId) throws Exception {
        flightService.deleteFlight(id,airlineId);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<FlightResponse> updateStatus(@PathVariable long id , @RequestParam FlightStatus status) throws Exception {
        return ResponseEntity.ok(flightService.updateFlightStatus(id,status));
    }


}

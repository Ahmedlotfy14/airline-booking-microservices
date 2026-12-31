package com.ahmed.service;

import com.ahmed.payload.request.FlightInstanceRequest;
import com.ahmed.payload.response.FlightInstanceResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface FlightInstanceService {

    // DAY 8: the seat count will come from the aircraft. DAY 11: this method also publishes a Kafka event.
    FlightInstanceResponse createFlightInstance(FlightInstanceRequest request);

    List<FlightInstanceResponse> getFlightInstances();

    FlightInstanceResponse getFlightInstanceById(Long id);

    Page<FlightInstanceResponse> getByAirlineId(Long airlineId,
                                                Long departureAirportId,
                                                Long arrivalAirportId,
                                                Long flightId,
                                                LocalDate onDate,
                                                Pageable pageable);

    FlightInstanceResponse updateFlightInstance(Long id, FlightInstanceRequest request);

    void deleteFlightInstance(Long id);

    Map<Long, FlightInstanceResponse> getFlightInstancesByIds(List<Long> ids);
}

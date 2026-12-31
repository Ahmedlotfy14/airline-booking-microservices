package com.ahmed.service.impl;

import com.ahmed.mapper.FlightInstanceMapper;
import com.ahmed.model.Flight;
import com.ahmed.model.FlightInstance;
import com.ahmed.payload.request.FlightInstanceRequest;
import com.ahmed.payload.response.FlightInstanceResponse;
import com.ahmed.repository.FlightInstanceRepository;
import com.ahmed.repository.FlightRepository;
import com.ahmed.service.FlightInstanceService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class FlightInstanceServiceImpl implements FlightInstanceService {

    private final FlightInstanceRepository flightInstanceRepository;
    private final FlightRepository flightRepository;

    // DAY 8: add AirlineClient and LocationClient (Feign)
    // DAY 11: add FlightInstanceEventProducer (Kafka)

    @Override
    public FlightInstanceResponse createFlightInstance(FlightInstanceRequest request) {
        Flight flight = flightRepository.findById(request.getFlightId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Flight not found with id: " + request.getFlightId()));

        if (request.getArrivalDateTime().isBefore(request.getDepartureDateTime())) {
            throw new IllegalArgumentException("Arrival must be after departure");
        }

        // The mapper copies the airline and airports from the flight when the request has none,
        // and sets availableSeats = totalSeats when it is missing.
        // DAY 8: totalSeats will come from the aircraft instead of the request.
        FlightInstance saved = flightInstanceRepository.save(
                FlightInstanceMapper.toEntity(request, flight));

        // DAY 11: publish the "flight-instance-created" event here so seat-service can create the seats

        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FlightInstanceResponse> getFlightInstances() {
        return flightInstanceRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public FlightInstanceResponse getFlightInstanceById(Long id) {
        FlightInstance fi = flightInstanceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Flight instance not found with id: " + id));
        return toResponse(fi);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<FlightInstanceResponse> getByAirlineId(Long airlineId,
                                                       Long departureAirportId,
                                                       Long arrivalAirportId,
                                                       Long flightId,
                                                       LocalDate onDate,
                                                       Pageable pageable) {
        LocalDateTime start = onDate != null ? onDate.atStartOfDay() : null;
        LocalDateTime end = onDate != null ? onDate.plusDays(1).atStartOfDay() : null;

        return flightInstanceRepository.findByAirlineIdWithFilters(
                airlineId, departureAirportId, arrivalAirportId, flightId, start, end, pageable
        ).map(this::toResponse);
    }

    @Override
    public FlightInstanceResponse updateFlightInstance(Long id, FlightInstanceRequest request) {
        FlightInstance existing = flightInstanceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Flight instance not found with id: " + id));
        FlightInstanceMapper.updateEntity(request, existing);
        return toResponse(flightInstanceRepository.save(existing));
    }

    @Override
    public void deleteFlightInstance(Long id) {
        FlightInstance fi = flightInstanceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Flight instance not found with id: " + id));
        flightInstanceRepository.delete(fi);
    }

    @Override
    @Transactional(readOnly = true)
    public Map<Long, FlightInstanceResponse> getFlightInstancesByIds(List<Long> ids) {
        if (ids == null || ids.isEmpty()) return Map.of();
        return flightInstanceRepository.findAllByIdInWithFlight(ids).stream()
                .collect(Collectors.toMap(FlightInstance::getId, this::toResponse));
    }

    // DAY 8: fetch the airline, aircraft and airports with Feign and call the 5-argument mapper
    private FlightInstanceResponse toResponse(FlightInstance fi) {
        return FlightInstanceMapper.toResponse(fi);
    }
}

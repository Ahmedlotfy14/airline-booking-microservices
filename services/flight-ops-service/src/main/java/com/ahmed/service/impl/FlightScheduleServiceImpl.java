package com.ahmed.service.impl;

import com.ahmed.enums.FlightStatus;
import com.ahmed.mapper.FlightMapper;
import com.ahmed.mapper.FlightScheduleMapper;
import com.ahmed.model.Flight;
import com.ahmed.model.FlightSchedule;
import com.ahmed.payload.request.FlightInstanceRequest;
import com.ahmed.payload.request.FlightScheduleRequest;
import com.ahmed.payload.response.FlightScheduleResponse;
import com.ahmed.repository.FlightRepository;
import com.ahmed.repository.FlightScheduleRepository;
import com.ahmed.service.FlightInstanceService;
import com.ahmed.service.FlightScheduleService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class FlightScheduleServiceImpl implements FlightScheduleService {

    private final FlightScheduleRepository flightScheduleRepository;
    private final FlightRepository flightRepository;
    private final FlightInstanceService flightInstanceService;

    // DAY 8: add AirlineClient and LocationClient (Feign)

    @Override
    public FlightScheduleResponse createFlightSchedule(FlightScheduleRequest request) {
        Flight flight = flightRepository.findById(request.getFlightId()).orElseThrow(EntityNotFoundException::new);
        if (request.getEndDate().isBefore(request.getStartDate())) {throw new IllegalArgumentException("End date must be after start date");}
        if (request.getOperatingDays() == null || request.getOperatingDays().isEmpty()) {throw new IllegalArgumentException("Operating days cannot be empty");}
        FlightSchedule flightSchedule = flightScheduleRepository.save(FlightScheduleMapper.toEntity(request,flight));
        List<DayOfWeek> operatingDays = flightSchedule.getOperatingDays();
        for(LocalDate date = flightSchedule.getStartDate();
            !date.isAfter(flightSchedule.getEndDate());
            date = date.plusDays(1)) {
            if (operatingDays.contains(date.getDayOfWeek())) {
                FlightInstanceRequest instanceRequest = FlightInstanceRequest.builder()
                        .scheduleId(flightSchedule.getId())
                        .flightId(flight.getId())
                        .departureAirportId(flightSchedule.getDepartureAirportId())
                        .arrivalAirportId(flightSchedule.getArrivalAirportId())
                        .departureDateTime(LocalDateTime.of(date, flightSchedule.getDepartureTime()))
                        .arrivalDateTime(LocalDateTime.of(date, flightSchedule.getArrivalTime()))
                        // DAY 8: the seat count will come from the aircraft (Feign), not from the request
                        .totalSeats(request.getTotalSeats())
                        .status(FlightStatus.SCHEDULED)
                        .build();
                flightInstanceService.createFlightInstance(instanceRequest);
            }
        }

        return toResponse(flightSchedule);
    }

    @Override
    @Transactional(readOnly = true)
    public FlightScheduleResponse getFlightScheduleById(Long id) {
        FlightSchedule schedule = flightScheduleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Flight schedule not found with id: " + id));
        return toResponse(schedule);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FlightScheduleResponse> getFlightScheduleByAirline(Long airlineId) {
        return flightScheduleRepository.findByFlightAirlineId(airlineId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public FlightScheduleResponse updateFlightSchedule(Long id, FlightScheduleRequest request) {
        FlightSchedule existing = flightScheduleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Flight schedule not found with id: " + id));
        FlightScheduleMapper.updateEntity(request, existing);
        return toResponse(flightScheduleRepository.save(existing));
    }

    @Override
    public void deleteFlightSchedule(Long id) {
        FlightSchedule schedule = flightScheduleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Flight schedule not found with id: " + id));
        flightScheduleRepository.delete(schedule);
    }

    // DAY 8: fetch both airports with Feign and call the 3-argument mapper
    private FlightScheduleResponse toResponse(FlightSchedule schedule) {
        return FlightScheduleMapper.toResponse(schedule);
    }
}

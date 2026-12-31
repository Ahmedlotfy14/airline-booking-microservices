package com.ahmed.repository;

import com.ahmed.enums.FlightStatus;
import com.ahmed.model.FlightInstance;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

// DAY 12 adds the search queries and JpaSpecificationExecutor here.
public interface FlightInstanceRepository extends JpaRepository<FlightInstance, Long> {

    @Query("SELECT fi FROM FlightInstance fi WHERE fi.airlineId = :airlineId" +
            " AND (:departureAirportId IS NULL OR fi.departureAirportId = :departureAirportId)" +
            " AND (:arrivalAirportId IS NULL OR fi.arrivalAirportId = :arrivalAirportId)" +
            " AND (:flightId IS NULL OR fi.flight.id = :flightId)" +
            " AND (:dayStart IS NULL OR fi.departureDateTime >= :dayStart)" +
            " AND (:dayEnd IS NULL OR fi.departureDateTime < :dayEnd)")
    Page<FlightInstance> findByAirlineIdWithFilters(
            @Param("airlineId") Long airlineId,
            @Param("departureAirportId") Long departureAirportId,
            @Param("arrivalAirportId") Long arrivalAirportId,
            @Param("flightId") Long flightId,
            @Param("dayStart") LocalDateTime dayStart,
            @Param("dayEnd") LocalDateTime dayEnd,
            Pageable pageable);

    Page<FlightInstance> findByStatus(FlightStatus status, Pageable pageable);

    @Query("SELECT fi FROM FlightInstance fi JOIN FETCH fi.flight WHERE fi.id IN :ids")
    List<FlightInstance> findAllByIdInWithFlight(@Param("ids") Collection<Long> ids);
}

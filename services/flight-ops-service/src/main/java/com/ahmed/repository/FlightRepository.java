package com.ahmed.repository;


import com.ahmed.model.Flight;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.awt.print.Pageable;
import java.util.Optional;


public interface FlightRepository extends JpaRepository<Flight,Long> {

    @Query(""" 
    select f from Flight f
    where f.airlineId = :airlineId
    and (:depId is null or f.departureAirportId = : depId)
    and (:arrId is null or f.aarivalAirportId = : arrId)
    """)
    Page<Flight> findByAirlineId(@Param("airlineId") long airlineId,
                                 @Param("depId") long depId,
                                 @Param("arrId") long arrId, Pageable pageable);
    boolean existsByFlightNumber(String flightNumber);
    boolean existsByFlightNumberAndIdNot(String flightNumber ,long id);
    Optional<Flight> findByAirlineIdAndId(long airlineId, long id);

}

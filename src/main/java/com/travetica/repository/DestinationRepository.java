package com.travetica.repository;

import com.travetica.entity.Destination;
import com.travetica.entity.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DestinationRepository extends JpaRepository<Destination, Long> {
    
    List<Destination> findByTrip(Trip trip);
    
    List<Destination> findByTripId(Long tripId);
}

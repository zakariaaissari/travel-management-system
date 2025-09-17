package com.travetica.repository;

import com.travetica.entity.Trip;
import com.travetica.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TripRepository extends JpaRepository<Trip, Long> {
    
    List<Trip> findByUser(User user);
    
    List<Trip> findByUserId(Long userId);
    
    List<Trip> findByStatus(Trip.TripStatus status);
}

package com.travetica.controller;

import com.travetica.dto.TripDto;
import com.travetica.service.TripService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/trips")
public class TripController {
    
    @Autowired
    private TripService tripService;

    @GetMapping
    public ResponseEntity<List<TripDto>> getAllTrips() {
        List<TripDto> trips = tripService.getAllTrips();
        return ResponseEntity.ok(trips);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TripDto>> getTripsByUserId(@PathVariable Long userId) {
        List<TripDto> trips = tripService.getTripsByUserId(userId);
        return ResponseEntity.ok(trips);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TripDto> getTripById(@PathVariable Long id) {
        Optional<TripDto> trip = tripService.getTripById(id);
        return trip.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TripDto> createTrip(@Valid @RequestBody TripDto tripDto) {
        // Get current user ID from security context
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        // In a real application, you would get the user ID from the authentication
        Long userId = 1L; // This should be retrieved from the authenticated user
        
        TripDto createdTrip = tripService.createTrip(tripDto, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTrip);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TripDto> updateTrip(@PathVariable Long id, @Valid @RequestBody TripDto tripDto) {
        Optional<TripDto> updatedTrip = tripService.updateTrip(id, tripDto);
        return updatedTrip.map(ResponseEntity::ok)
                         .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrip(@PathVariable Long id) {
        boolean deleted = tripService.deleteTrip(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}

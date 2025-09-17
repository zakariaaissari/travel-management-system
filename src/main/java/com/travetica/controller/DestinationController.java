package com.travetica.controller;

import com.travetica.dto.DestinationDto;
import com.travetica.service.DestinationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/destinations")
public class DestinationController {
    
    @Autowired
    private DestinationService destinationService;

    @GetMapping
    public ResponseEntity<List<DestinationDto>> getAllDestinations() {
        List<DestinationDto> destinations = destinationService.getAllDestinations();
        return ResponseEntity.ok(destinations);
    }

    @GetMapping("/trip/{tripId}")
    public ResponseEntity<List<DestinationDto>> getDestinationsByTripId(@PathVariable Long tripId) {
        List<DestinationDto> destinations = destinationService.getDestinationsByTripId(tripId);
        return ResponseEntity.ok(destinations);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DestinationDto> getDestinationById(@PathVariable Long id) {
        Optional<DestinationDto> destination = destinationService.getDestinationById(id);
        return destination.map(ResponseEntity::ok)
                         .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/trip/{tripId}")
    public ResponseEntity<DestinationDto> createDestination(@PathVariable Long tripId, 
                                                          @Valid @RequestBody DestinationDto destinationDto) {
        DestinationDto createdDestination = destinationService.createDestination(destinationDto, tripId);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdDestination);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DestinationDto> updateDestination(@PathVariable Long id, 
                                                          @Valid @RequestBody DestinationDto destinationDto) {
        Optional<DestinationDto> updatedDestination = destinationService.updateDestination(id, destinationDto);
        return updatedDestination.map(ResponseEntity::ok)
                                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDestination(@PathVariable Long id) {
        boolean deleted = destinationService.deleteDestination(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}

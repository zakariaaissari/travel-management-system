package com.travetica.service;

import com.travetica.dto.DestinationDto;
import com.travetica.entity.Destination;
import com.travetica.entity.Trip;
import com.travetica.repository.DestinationRepository;
import com.travetica.repository.TripRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class DestinationService {
    
    @Autowired
    private DestinationRepository destinationRepository;

    @Autowired
    private TripRepository tripRepository;

    public List<DestinationDto> getAllDestinations() {
        return destinationRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<DestinationDto> getDestinationsByTripId(Long tripId) {
        return destinationRepository.findByTripId(tripId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public Optional<DestinationDto> getDestinationById(Long id) {
        return destinationRepository.findById(id)
                .map(this::convertToDto);
    }

    public DestinationDto createDestination(DestinationDto destinationDto, Long tripId) {
        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new RuntimeException("Trip not found"));

        Destination destination = new Destination(destinationDto.getName(), 
                                                destinationDto.getCity(),
                                                destinationDto.getCountry(),
                                                destinationDto.getDescription(),
                                                destinationDto.getArrivalDate(),
                                                destinationDto.getDepartureDate(),
                                                trip);

        Destination savedDestination = destinationRepository.save(destination);
        return convertToDto(savedDestination);
    }

    public Optional<DestinationDto> updateDestination(Long id, DestinationDto destinationDto) {
        return destinationRepository.findById(id)
                .map(destination -> {
                    destination.setName(destinationDto.getName());
                    destination.setCity(destinationDto.getCity());
                    destination.setCountry(destinationDto.getCountry());
                    destination.setDescription(destinationDto.getDescription());
                    destination.setArrivalDate(destinationDto.getArrivalDate());
                    destination.setDepartureDate(destinationDto.getDepartureDate());
                    return convertToDto(destinationRepository.save(destination));
                });
    }

    public boolean deleteDestination(Long id) {
        if (destinationRepository.existsById(id)) {
            destinationRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private DestinationDto convertToDto(Destination destination) {
        DestinationDto dto = new DestinationDto();
        dto.setId(destination.getId());
        dto.setName(destination.getName());
        dto.setCity(destination.getCity());
        dto.setCountry(destination.getCountry());
        dto.setDescription(destination.getDescription());
        dto.setArrivalDate(destination.getArrivalDate());
        dto.setDepartureDate(destination.getDepartureDate());
        dto.setTripId(destination.getTrip().getId());
        return dto;
    }
}

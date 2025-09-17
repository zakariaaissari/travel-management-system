package com.travetica.service;

import com.travetica.dto.TripDto;
import com.travetica.entity.Trip;
import com.travetica.entity.User;
import com.travetica.repository.TripRepository;
import com.travetica.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class TripService {
    
    @Autowired
    private TripRepository tripRepository;

    @Autowired
    private UserRepository userRepository;

    public List<TripDto> getAllTrips() {
        return tripRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<TripDto> getTripsByUserId(Long userId) {
        return tripRepository.findByUserId(userId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public Optional<TripDto> getTripById(Long id) {
        return tripRepository.findById(id)
                .map(this::convertToDto);
    }

    public TripDto createTrip(TripDto tripDto, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Trip trip = new Trip(tripDto.getTitle(), tripDto.getDescription(), 
                           tripDto.getStartDate(), tripDto.getEndDate(), 
                           tripDto.getBudget(), user);

        Trip savedTrip = tripRepository.save(trip);
        return convertToDto(savedTrip);
    }

    public Optional<TripDto> updateTrip(Long id, TripDto tripDto) {
        return tripRepository.findById(id)
                .map(trip -> {
                    trip.setTitle(tripDto.getTitle());
                    trip.setDescription(tripDto.getDescription());
                    trip.setStartDate(tripDto.getStartDate());
                    trip.setEndDate(tripDto.getEndDate());
                    trip.setBudget(tripDto.getBudget());
                    trip.setStatus(tripDto.getStatus());
                    return convertToDto(tripRepository.save(trip));
                });
    }

    public boolean deleteTrip(Long id) {
        if (tripRepository.existsById(id)) {
            tripRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private TripDto convertToDto(Trip trip) {
        TripDto dto = new TripDto();
        dto.setId(trip.getId());
        dto.setTitle(trip.getTitle());
        dto.setDescription(trip.getDescription());
        dto.setStartDate(trip.getStartDate());
        dto.setEndDate(trip.getEndDate());
        dto.setBudget(trip.getBudget());
        dto.setStatus(trip.getStatus());
        dto.setUserId(trip.getUser().getId());
        return dto;
    }
}

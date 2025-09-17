package com.travetica.service;

import com.travetica.dto.ExpenseDto;
import com.travetica.entity.Expense;
import com.travetica.entity.Trip;
import com.travetica.repository.ExpenseRepository;
import com.travetica.repository.TripRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class ExpenseService {
    
    @Autowired
    private ExpenseRepository expenseRepository;

    @Autowired
    private TripRepository tripRepository;

    public List<ExpenseDto> getAllExpenses() {
        return expenseRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<ExpenseDto> getExpensesByTripId(Long tripId) {
        return expenseRepository.findByTripId(tripId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public Optional<ExpenseDto> getExpenseById(Long id) {
        return expenseRepository.findById(id)
                .map(this::convertToDto);
    }

    public ExpenseDto createExpense(ExpenseDto expenseDto, Long tripId) {
        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new RuntimeException("Trip not found"));

        Expense expense = new Expense(expenseDto.getTitle(), 
                                   expenseDto.getDescription(),
                                   expenseDto.getAmount(),
                                   expenseDto.getCategory(),
                                   expenseDto.getExpenseDate(),
                                   trip);

        Expense savedExpense = expenseRepository.save(expense);
        return convertToDto(savedExpense);
    }

    public Optional<ExpenseDto> updateExpense(Long id, ExpenseDto expenseDto) {
        return expenseRepository.findById(id)
                .map(expense -> {
                    expense.setTitle(expenseDto.getTitle());
                    expense.setDescription(expenseDto.getDescription());
                    expense.setAmount(expenseDto.getAmount());
                    expense.setCategory(expenseDto.getCategory());
                    expense.setExpenseDate(expenseDto.getExpenseDate());
                    return convertToDto(expenseRepository.save(expense));
                });
    }

    public boolean deleteExpense(Long id) {
        if (expenseRepository.existsById(id)) {
            expenseRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private ExpenseDto convertToDto(Expense expense) {
        ExpenseDto dto = new ExpenseDto();
        dto.setId(expense.getId());
        dto.setTitle(expense.getTitle());
        dto.setDescription(expense.getDescription());
        dto.setAmount(expense.getAmount());
        dto.setCategory(expense.getCategory());
        dto.setExpenseDate(expense.getExpenseDate());
        dto.setTripId(expense.getTrip().getId());
        return dto;
    }
}

package com.travetica.repository;

import com.travetica.entity.Expense;
import com.travetica.entity.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    
    List<Expense> findByTrip(Trip trip);
    
    List<Expense> findByTripId(Long tripId);
    
    List<Expense> findByCategory(Expense.ExpenseCategory category);
}

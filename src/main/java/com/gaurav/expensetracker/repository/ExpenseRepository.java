package com.gaurav.expensetracker.repository;

import com.gaurav.expensetracker.model.Expense;
import com.gaurav.expensetracker.model.ExpenseCategory;
import com.gaurav.expensetracker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    // Optionally add custom methods for fetching expenses
    List<Expense> findByUser(User user);
    List<Expense> findByUserAndCategory(User user, ExpenseCategory category);
}

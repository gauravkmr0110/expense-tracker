package com.gaurav.expensetracker.controller;

import com.gaurav.expensetracker.model.Expense;
import com.gaurav.expensetracker.model.ExpenseCategory;
import com.gaurav.expensetracker.model.User;
import com.gaurav.expensetracker.service.ExpenseService;
import com.gaurav.expensetracker.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @Autowired
    private UserService userService;

    // Helper method to get currently authenticated user
    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        return userService.findByUsername(username);
    }

    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        User user = getCurrentUser();
        // Assuming a method to get expenses for user; if not, get all
        List<Expense> userExpenses = expenseService.getAllExpensesForUser(user);
        model.addAttribute("expenses", userExpenses);
        return "dashboard";
    }

    @GetMapping("/add")
    public String showAddExpenseForm(Model model) {
        model.addAttribute("expense", new Expense());
        model.addAttribute("categories", ExpenseCategory.values());
        return "add-expense";
    }

    @PostMapping("/add")
    public String addExpense(@ModelAttribute Expense expense) {
        expense.setDate(LocalDate.now());

        // Set currently authenticated user on the expense before saving
        expense.setUser(getCurrentUser());

        expenseService.saveExpense(expense);
        return "redirect:/expenses/dashboard";
    }

    @GetMapping
    public String viewAllExpenses(Model model) {
        User user = getCurrentUser();
        List<Expense> userExpenses = expenseService.getAllExpensesForUser(user);
        model.addAttribute("expenses", userExpenses);
        return "expenses";
    }

    @GetMapping("/delete/{id}")
    public String deleteExpense(@PathVariable Long id) {
        expenseService.deleteExpense(id);
        return "redirect:/expenses";
    }
}

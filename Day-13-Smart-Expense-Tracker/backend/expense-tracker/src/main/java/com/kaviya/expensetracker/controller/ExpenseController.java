
package com.kaviya.expensetracker.controller;

import com.kaviya.expensetracker.model.Expense;
import com.kaviya.expensetracker.repository.ExpenseRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseRepository repository;

    public ExpenseController(ExpenseRepository repository) {
        this.repository = repository;
    }

    // Add an expense
    @PostMapping
    public Expense addExpense(@RequestBody Expense expense) {
        return repository.save(expense);
    }

    // View all expenses
    @GetMapping
    public List<Expense> getAllExpenses() {
        return repository.findAll();
    }

    // Edit an expense
    @PutMapping("/{id}")
    public Expense updateExpense(
            @PathVariable Long id,
            @RequestBody Expense updatedExpense) {

        Expense expense = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found"));

        expense.setDescription(updatedExpense.getDescription());
        expense.setAmount(updatedExpense.getAmount());
        expense.setCategory(updatedExpense.getCategory());
        expense.setDate(updatedExpense.getDate());

        return repository.save(expense);
    }

    // Delete an expense
    @DeleteMapping("/{id}")
    public void deleteExpense(@PathVariable Long id) {
        repository.deleteById(id);
    }

    // Get monthly expense summary
    @GetMapping("/summary/{year}/{month}")
    public Map<String, Object> getMonthlySummary(
            @PathVariable int year,
            @PathVariable int month) {

        List<Expense> expenses = repository.findAll().stream()
                .filter(expense ->
                        expense.getDate().getYear() == year &&
                        expense.getDate().getMonthValue() == month)
                .collect(Collectors.toList());

        double total = expenses.stream()
                .mapToDouble(Expense::getAmount)
                .sum();

        Map<String, Double> categoryTotals = expenses.stream()
                .collect(Collectors.groupingBy(
                        Expense::getCategory,
                        Collectors.summingDouble(Expense::getAmount)
                ));

        return Map.of(
                "year", year,
                "month", month,
                "totalExpenses", total,
                "expenseCount", expenses.size(),
                "categoryTotals", categoryTotals
        );
    }
}

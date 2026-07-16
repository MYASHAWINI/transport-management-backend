package com.example.transport.service;

import com.example.transport.entity.ExpenseEntry;
import com.example.transport.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseService {
    private final ExpenseRepository repository;

    public List<ExpenseEntry> getAllExpenses() {
        return repository.findAll();
    }

    public ExpenseEntry createExpense(ExpenseEntry expense) {
        return repository.save(expense);
    }
}

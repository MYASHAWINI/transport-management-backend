package com.example.transport.service;

import com.example.transport.repository.CollectionRepository;
import com.example.transport.repository.DieselRepository;
import com.example.transport.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class DashboardService {
    private final CollectionRepository collectionRepository;
    private final DieselRepository dieselRepository;
    private final ExpenseRepository expenseRepository;

    public Map<String, Object> getDashboardSummary() {
        double totalCollection = collectionRepository.findAll().stream()
                .mapToDouble(c -> c.getTotalCollection() == null ? 0 : c.getTotalCollection())
                .sum();

        double totalDiesel = dieselRepository.findAll().stream()
                .mapToDouble(c -> c.getAmount() == null ? 0 : c.getAmount())
                .sum();

        double totalExpenses = expenseRepository.findAll().stream()
                .mapToDouble(c -> c.getAmount() == null ? 0 : c.getAmount())
                .sum();

        double profit = totalCollection - totalDiesel - totalExpenses;

        Map<String, Object> summary = new HashMap<>();
        summary.put("totalCollection", totalCollection);
        summary.put("totalDiesel", totalDiesel);
        summary.put("totalExpenses", totalExpenses);
        summary.put("profit", profit);
        return summary;
    }
}

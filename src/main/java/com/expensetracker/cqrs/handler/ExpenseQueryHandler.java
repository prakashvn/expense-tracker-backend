package com.expensetracker.cqrs.handler;

import com.expensetracker.cqrs.query.GetAllExpensesQuery;
import com.expensetracker.cqrs.query.GetExpenseByIdQuery;
import com.expensetracker.dto.ExpenseDTO;
import com.expensetracker.entity.Expense;
import com.expensetracker.exception.ExpenseNotFoundException;
import com.expensetracker.repository.ExpenseRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ExpenseQueryHandler {

    @Autowired
    private ExpenseRepository expenseRepository;

    @QueryHandler
    public List<ExpenseDTO> handle(GetAllExpensesQuery query) {
        return expenseRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @QueryHandler
    public ExpenseDTO handle(GetExpenseByIdQuery query) {
        Expense expense = expenseRepository.findById(query.getExpenseId())
                .orElseThrow(() -> new ExpenseNotFoundException("Expense not found with id: " + query.getExpenseId()));
        return convertToDTO(expense);
    }

    private ExpenseDTO convertToDTO(Expense expense) {
        return new ExpenseDTO(expense.getId(), expense.getDescription(), expense.getAmount(), expense.getDate());
    }
}

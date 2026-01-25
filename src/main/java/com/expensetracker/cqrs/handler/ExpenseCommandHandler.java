package com.expensetracker.cqrs.handler;

import com.expensetracker.cqrs.command.CreateExpenseCommand;
import com.expensetracker.cqrs.command.DeleteExpenseCommand;
import com.expensetracker.cqrs.command.UpdateExpenseCommand;
import com.expensetracker.entity.Expense;
import com.expensetracker.exception.ExpenseNotFoundException;
import com.expensetracker.repository.ExpenseRepository;
import org.axonframework.commandhandling.CommandHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ExpenseCommandHandler {

    @Autowired
    private ExpenseRepository expenseRepository;

    @CommandHandler
    public void handle(CreateExpenseCommand command) {
        Expense expense = new Expense();
        // Don't set ID for new expenses - let database auto-generate it
        if (command.getExpenseId() != null) {
            expense.setId(command.getExpenseId());
        }
        expense.setDescription(command.getDescription());
        expense.setAmount(command.getAmount());
        expense.setDate(command.getDate());
        expenseRepository.save(expense);
    }

    @CommandHandler
    public void handle(UpdateExpenseCommand command) {
        Expense expense = expenseRepository.findById(command.getExpenseId())
                .orElseThrow(() -> new ExpenseNotFoundException("Expense not found with id: " + command.getExpenseId()));
        expense.setDescription(command.getDescription());
        expense.setAmount(command.getAmount());
        expense.setDate(command.getDate());
        expenseRepository.save(expense);
    }

    @CommandHandler
    public void handle(DeleteExpenseCommand command) {
        if (!expenseRepository.existsById(command.getExpenseId())) {
            throw new ExpenseNotFoundException("Expense not found with id: " + command.getExpenseId());
        }
        expenseRepository.deleteById(command.getExpenseId());
    }
}

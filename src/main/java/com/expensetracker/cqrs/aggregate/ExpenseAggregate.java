package com.expensetracker.cqrs.aggregate;

import com.expensetracker.cqrs.command.CreateExpenseCommand;
import com.expensetracker.cqrs.command.DeleteExpenseCommand;
import com.expensetracker.cqrs.command.UpdateExpenseCommand;
import com.expensetracker.entity.Expense;
import com.expensetracker.repository.ExpenseRepository;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;
import org.springframework.beans.factory.annotation.Autowired;
import java.math.BigDecimal;
import java.time.LocalDate;

@Aggregate
public class ExpenseAggregate {

    @AggregateIdentifier
    private Long expenseId;
    private String description;
    private BigDecimal amount;
    private LocalDate date;

    @Autowired(required = false)
    private transient ExpenseRepository expenseRepository;

    public ExpenseAggregate() {
        // Required by Axon for aggregate instantiation
    }

    @CommandHandler
    public ExpenseAggregate(CreateExpenseCommand command) {
        this.expenseId = command.getExpenseId();
        this.description = command.getDescription();
        this.amount = command.getAmount();
        this.date = command.getDate();
    }

    @CommandHandler
    public void handle(UpdateExpenseCommand command) {
        this.description = command.getDescription();
        this.amount = command.getAmount();
        this.date = command.getDate();
    }

    @CommandHandler
    public void handle(DeleteExpenseCommand command) {
        // Mark as deleted in Axon
    }

    // Getters
    public Long getExpenseId() {
        return expenseId;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }
}


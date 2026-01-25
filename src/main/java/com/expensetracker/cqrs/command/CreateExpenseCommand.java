package com.expensetracker.cqrs.command;

import org.axonframework.modelling.command.TargetAggregateIdentifier;
import java.math.BigDecimal;
import java.time.LocalDate;

public class CreateExpenseCommand {

    @TargetAggregateIdentifier
    private final Long expenseId;
    private final String description;
    private final BigDecimal amount;
    private final LocalDate date;

    public CreateExpenseCommand(Long expenseId, String description, BigDecimal amount, LocalDate date) {
        this.expenseId = expenseId;
        this.description = description;
        this.amount = amount;
        this.date = date;
    }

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

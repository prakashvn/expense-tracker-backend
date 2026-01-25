package com.expensetracker.cqrs.command;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public class DeleteExpenseCommand {

    @TargetAggregateIdentifier
    private final Long expenseId;

    public DeleteExpenseCommand(Long expenseId) {
        this.expenseId = expenseId;
    }

    public Long getExpenseId() {
        return expenseId;
    }
}

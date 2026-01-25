package com.expensetracker.cqrs.query;

public class GetExpenseByIdQuery {

    private final Long expenseId;

    public GetExpenseByIdQuery(Long expenseId) {
        this.expenseId = expenseId;
    }

    public Long getExpenseId() {
        return expenseId;
    }
}

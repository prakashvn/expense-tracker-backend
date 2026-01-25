package com.expensetracker.controller;

import com.expensetracker.cqrs.command.CreateExpenseCommand;
import com.expensetracker.cqrs.command.DeleteExpenseCommand;
import com.expensetracker.cqrs.command.UpdateExpenseCommand;
import com.expensetracker.cqrs.query.GetAllExpensesQuery;
import com.expensetracker.cqrs.query.GetExpenseByIdQuery;
import com.expensetracker.dto.CreateExpenseRequest;
import com.expensetracker.dto.ExpenseDTO;
import com.expensetracker.dto.UpdateExpenseRequest;
import jakarta.validation.Valid;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    @Autowired
    private CommandGateway commandGateway;

    @Autowired
    private QueryGateway queryGateway;

    @GetMapping
    public CompletableFuture<List<ExpenseDTO>> getAllExpenses() {
        return queryGateway.query(new GetAllExpensesQuery(), ResponseTypes.multipleInstancesOf(ExpenseDTO.class));
    }

    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<ExpenseDTO>> getExpenseById(@PathVariable Long id) {
        return queryGateway.query(new GetExpenseByIdQuery(id), ExpenseDTO.class)
                .thenApply(ResponseEntity::ok)
                .exceptionally(ex -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public CompletableFuture<ResponseEntity<String>> createExpense(@Valid @RequestBody CreateExpenseRequest request) {
        // Use null for ID on creation to let database auto-generate it
        CreateExpenseCommand command = new CreateExpenseCommand(
                null,
                request.getDescription(),
                request.getAmount(),
                request.getDate()
        );
        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.ok("Expense created successfully"))
                .exceptionally(ex -> ResponseEntity.badRequest().build());
    }

    @PutMapping("/{id}")
    public CompletableFuture<ResponseEntity<String>> updateExpense(@PathVariable Long id, @Valid @RequestBody UpdateExpenseRequest request) {
        UpdateExpenseCommand command = new UpdateExpenseCommand(
                id,
                request.getDescription(),
                request.getAmount(),
                request.getDate()
        );
        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.ok("Expense updated successfully"))
                .exceptionally(ex -> ResponseEntity.badRequest().build());
    }

    @DeleteMapping("/{id}")
    public CompletableFuture<ResponseEntity<Void>> deleteExpense(@PathVariable Long id) {
        DeleteExpenseCommand command = new DeleteExpenseCommand(id);
        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.noContent().<Void>build())
                .exceptionally(ex -> ResponseEntity.notFound().build());
    }

}
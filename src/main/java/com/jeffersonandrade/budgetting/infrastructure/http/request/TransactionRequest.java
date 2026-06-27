package com.jeffersonandrade.budgetting.infrastructure.http.request;

import com.jeffersonandrade.budgetting.application.input.PersistTransactionInput;
import com.jeffersonandrade.budgetting.domain.Category;

public record TransactionRequest(String description, Category category, long amount) {

    public PersistTransactionInput toInput(){
        return new PersistTransactionInput(description,
                amount,
                category);
    }
}

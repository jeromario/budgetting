package com.jeffersonandrade.budgetting.infrastructure.http.response;

import com.jeffersonandrade.budgetting.application.output.TransactionOutput;

public record TransactionResponse(String id, String description, String category, double value) {

    public static TransactionResponse from(TransactionOutput output) {
        return new TransactionResponse(
                output.id(),
                output.description(),
                output.category(),
                output.value()
        );
    }
}

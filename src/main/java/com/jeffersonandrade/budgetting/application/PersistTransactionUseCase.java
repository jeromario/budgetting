package com.jeffersonandrade.budgetting.application;

import com.jeffersonandrade.budgetting.application.input.PersistTransactionInput;
import com.jeffersonandrade.budgetting.application.output.TransactionOutput;
import com.jeffersonandrade.budgetting.domain.Category;
import com.jeffersonandrade.budgetting.domain.Transaction;
import com.jeffersonandrade.budgetting.domain.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class PersistTransactionUseCase {

    private final TransactionRepository transactionRepository;

    public PersistTransactionUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Tool(name = "persist-transaction", description = "Persiste um nova transação financeira.")
    public TransactionOutput execute(PersistTransactionInput input) {

        var transaction = transactionRepository.save(new Transaction(input.description(), input.amount(), input.category()));

        return TransactionOutput.from(transaction);
    }
}

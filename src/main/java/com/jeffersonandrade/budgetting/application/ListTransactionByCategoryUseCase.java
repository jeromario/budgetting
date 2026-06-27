package com.jeffersonandrade.budgetting.application;

import com.jeffersonandrade.budgetting.application.output.TransactionOutput;
import com.jeffersonandrade.budgetting.domain.Category;
import com.jeffersonandrade.budgetting.domain.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListTransactionByCategoryUseCase {

    private final TransactionRepository transactionRepository;

    public ListTransactionByCategoryUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Tool(name = "list-transactions-by-category", description = "Lista transações financeiras por categoria")
    public List<TransactionOutput> execute(@ToolParam(description = "Categoria de uma transação") String category){
        return transactionRepository.findAllByCategory(Category.valueOf(category)).stream()
                .map(TransactionOutput::from).toList();
    }
}

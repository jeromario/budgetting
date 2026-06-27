package com.jeffersonandrade.budgetting.infrastructure.persistence.repository;

import com.jeffersonandrade.budgetting.domain.Category;
import com.jeffersonandrade.budgetting.domain.Transaction;
import com.jeffersonandrade.budgetting.domain.TransactionRepository;
import com.jeffersonandrade.budgetting.infrastructure.persistence.entity.TransactionEntity;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JpaTransactionRepository implements TransactionRepository {

    private final TransactionEntityRepository repository;

    public JpaTransactionRepository(TransactionEntityRepository repository) {
        this.repository = repository;
    }

    @Override
    public Transaction save(Transaction transaction) {
        var entity = repository.save(TransactionEntity.from(transaction));
        return entity.toDomain();
    }

    @Override
    public List<Transaction> findAllByCategory(Category category) {
        var listEntity = repository.findAllByCategory(category);
        return listEntity.stream().map(TransactionEntity::toDomain
        ).toList();
    }
}

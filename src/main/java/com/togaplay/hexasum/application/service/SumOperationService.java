package com.togaplay.hexasum.application.service;

import com.togaplay.hexasum.application.usecase.SumOperationUseCase;
import com.togaplay.hexasum.domain.model.Operation;
import com.togaplay.hexasum.domain.ports.out.EventPublisher;
import com.togaplay.hexasum.domain.ports.out.OperationRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class SumOperationService implements SumOperationUseCase {

    private final OperationRepository repository;
    private final EventPublisher eventPublisher;

    public SumOperationService(OperationRepository repository, EventPublisher eventPublisher) {
        this.repository = repository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public Operation execute(Operation input) {
        int result = input.getLeft() + input.getRight();
        Operation completed = input.withResult(result);
        Operation persisted = repository.save(completed);
        eventPublisher.publishOperationCompleted(persisted);
        return persisted;
    }
}

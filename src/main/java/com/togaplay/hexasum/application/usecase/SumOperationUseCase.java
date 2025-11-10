package com.togaplay.hexasum.application.usecase;

import com.togaplay.hexasum.domain.model.Operation;

public interface SumOperationUseCase {
    Operation execute(Operation input);
}

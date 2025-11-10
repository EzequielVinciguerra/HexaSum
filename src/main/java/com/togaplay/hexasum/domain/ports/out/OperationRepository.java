package com.togaplay.hexasum.domain.ports.out;

import com.togaplay.hexasum.domain.model.Operation;

public interface OperationRepository {
    Operation save(Operation op);
}
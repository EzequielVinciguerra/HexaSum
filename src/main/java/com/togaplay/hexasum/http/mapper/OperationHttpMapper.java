package com.togaplay.hexasum.http.mapper;

import com.togaplay.hexasum.domain.model.Operation;
import com.togaplay.hexasum.http.dto.OperationRequestDTO;
import com.togaplay.hexasum.http.dto.OperationResponseDTO;

public class OperationHttpMapper {
    public static Operation toDomain(OperationRequestDTO dto) {
        return Operation.createNew(dto.left, dto.right);
    }

    public static OperationResponseDTO toResponse(Operation op) {
        OperationResponseDTO r = new OperationResponseDTO();
        r.id = op.getId();
        r.left = op.getLeft();
        r.right = op.getRight();
        r.result = op.getResult();
        return r;
    }
}

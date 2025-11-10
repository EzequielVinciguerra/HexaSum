package com.togaplay.hexasum.domain.model;

import java.util.UUID;

public class Operation {
    private final UUID id;
    private final int left;
    private final int right;
    private final Integer result;

    public Operation(UUID id, int left, int right, Integer result) {
        this.id = id;
        this.left = left;
        this.right = right;
        this.result = result;
    }

    public static Operation createNew(int left, int right) {
        return new Operation(UUID.randomUUID(), left, right, null);
    }

    public Operation withResult(int result) {
        return new Operation(this.id, this.left, this.right, result);
    }

    public UUID getId() { return id; }
    public int getLeft() { return left; }
    public int getRight() { return right; }
    public Integer getResult() { return result; }
}

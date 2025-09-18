package com.solvians.showcase.api.interfaces;

import java.util.stream.Stream;

public interface UpdateGenerator<T> {
    Stream<T> generate();

    default Stream<T> generateQuotesSequential() {
        return generate().sequential();
    }
}
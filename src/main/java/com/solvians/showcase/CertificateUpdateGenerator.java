package com.solvians.showcase;

import com.solvians.showcase.api.interfaces.UpdateGenerator;
import com.solvians.showcase.generator.ISINGenerator;

import java.util.stream.IntStream;
import java.util.stream.Stream;

public class CertificateUpdateGenerator implements UpdateGenerator<CertificateUpdate> {
    private final int threads;
    private final int quotes;

    private final ISINGenerator generator = new ISINGenerator();

    public CertificateUpdateGenerator(int threads, int quotes) {
        this.threads = threads;
        this.quotes = quotes;
    }

    @Override
    public Stream<CertificateUpdate> generate() {
        return IntStream.range(0, threads * quotes)
                .mapToObj(i -> CertificateUpdate.random(generator))
                .parallel();
    }


}

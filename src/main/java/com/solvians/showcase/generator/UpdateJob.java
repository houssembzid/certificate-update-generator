package com.solvians.showcase.generator;

import com.solvians.showcase.CertificateUpdate;

import java.util.concurrent.Callable;

public class UpdateJob implements Callable<String> {
    private final ISINGenerator generator;

    public UpdateJob(ISINGenerator generator) {
        this.generator = generator;
    }

    @Override
    public String call() {
        var update = CertificateUpdate.random(generator);

        return update.toCsvLine();
    }
}

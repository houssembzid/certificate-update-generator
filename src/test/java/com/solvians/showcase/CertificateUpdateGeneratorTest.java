package com.solvians.showcase;

import org.junit.jupiter.api.Test;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class CertificateUpdateGeneratorTest {

    @Test
    public void generateQuotes() {
        CertificateUpdateGenerator certificateUpdateGenerator = new CertificateUpdateGenerator(10, 100);
        Stream<CertificateUpdate> updatesQuotes = certificateUpdateGenerator.generate();
        assertNotNull(updatesQuotes, "Quotes should not be null");
        assertEquals(10 * 100, updatesQuotes.count(), "Quotes count should be 1000");

    }
}
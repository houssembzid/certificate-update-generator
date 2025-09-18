package com.solvians.showcase;

import com.solvians.showcase.generator.ISINGenerator;

import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;

public record CertificateUpdate(
        long timestamp,
        String isin,
        double bidPrice,
        int bidSize,
        double askPrice,
        int askSize) {


    public static CertificateUpdate random(ISINGenerator IsinGenerator) {
        ThreadLocalRandom random = ThreadLocalRandom.current();

        return new CertificateUpdate(
                System.currentTimeMillis(),
                IsinGenerator.generateISIN(),
                roundTo2Decimals(ThreadLocalRandom.current().nextDouble(100.00, 200.01)),
                random.nextInt(1000, 5001),
                roundTo2Decimals(ThreadLocalRandom.current().nextDouble(100.00, 200.01)),
                random.nextInt(1000, 10001)
        );

    }

    private static double roundTo2Decimals(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    public String toCsvLine() {
        return String.format(Locale.US,"%d,%s,%.2f,%d,%.2f,%d",
                timestamp,
                isin,
                bidPrice,
                bidSize,
                askPrice,
                askSize
        );
    }

}
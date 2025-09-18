package com.solvians.showcase;

import com.solvians.showcase.api.interfaces.UpdateGenerator;

import java.util.stream.Stream;

public class App {

    public static void main(String[] args) {
        if (args.length < 3) {
            throw new RuntimeException("Expect at least number of threads and number of quotes and Mode. But got: \" + args");
        }

        int threads = Integer.parseInt(args[0]);
        int quotes = Integer.parseInt(args[1]);
        String mode = args[2];

        UpdateGenerator<CertificateUpdate> generator = new CertificateUpdateGenerator(threads, quotes);

        Stream<CertificateUpdate> updates = switch (mode) {
            case "sequential" -> generator.generate();
            case "parallel" -> generator.generateQuotesSequential();
            default ->
                    throw new IllegalArgumentException("Mode must be specified. Please use either 'sequential' or 'parallel'");
        };
        updates.forEach(System.out::println);

    }
}

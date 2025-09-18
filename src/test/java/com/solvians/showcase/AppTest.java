package com.solvians.showcase;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;


public class AppTest {

    @Test
    public void shouldThrowExceptionWhenLessThenTwoArgs() {
        RuntimeException thrownException = assertThrows(RuntimeException.class, () -> App.main(new String[]{"xxx"})
        );
        assertTrue(thrownException.getMessage().contains("Expect at least number of threads and number of quotes"));

    }

    @Test
    public void expectTwoIntArgs() {

        var numbersEx1 = Assertions.assertThrows(NumberFormatException.class, () -> {
            App.main(new String[]{"xxx", "zzz", "parallel"});
        });
        assertTrue(numbersEx1.getMessage().contains("For input string: \"xxx\""));

        var numbersEx2 = Assertions.assertThrows(NumberFormatException.class, () -> {
            App.main(new String[]{"10", "zzz", "parallel"});
        });
        assertEquals("For input string: \"zzz\"", numbersEx2.getMessage());
    }

    @ParameterizedTest(name = "Test generate {0} stream")
    @ValueSource(strings = {"parallel", "sequential"})
    void generate_shouldReturnCorrectNumberOfUpdates(String mode) {
        int threads = 5;
        int quotes = 10;

        CertificateUpdateGenerator generator = new CertificateUpdateGenerator(threads, quotes);

        Stream<CertificateUpdate> updates = switch (mode) {
            case "parallel" -> generator.generate();
            case "sequential" -> generator.generateQuotesSequential();
            default -> throw new IllegalArgumentException("Unknown mode: " + mode);
        };

        var updatedList = updates.toList();

        assertNotNull(updatedList, "Generated list should not be null");
        assertEquals(threads * quotes, updatedList.size(),
                "Number of updates should be equal to threads × quotes");

        updatedList.forEach(update -> {
            assertNotNull(update.isin(), "ISIN should not be null");
            assertFalse(update.isin().isBlank(), "ISIN should not be blank");
            assertTrue(update.bidPrice() >= 100 && update.bidPrice() <= 200, "Bid price in range");
            assertTrue(update.askPrice() >= 100 && update.askPrice() <= 200, "Ask price in range");
            assertTrue(update.bidSize() >= 1000 && update.bidSize() <= 5000, "Bid size in range");
            assertTrue(update.askSize() >= 1000 && update.askSize() <= 10000, "Ask size in range");
            assertTrue(update.timestamp() > 0, "Timestamp should be positive");
        });
    }
}

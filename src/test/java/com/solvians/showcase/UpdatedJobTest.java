package com.solvians.showcase;

import com.solvians.showcase.generator.ISINGenerator;
import com.solvians.showcase.generator.UpdateJob;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UpdatedJobTest {
   
    @Test
    void call_shouldReturnValidCsvLine() throws Exception {
        ISINGenerator generator = new ISINGenerator();
        var task = new UpdateJob(generator);

        String csvLine = task.call();
        assertNotNull(csvLine);

        String[] parts = csvLine.split(",");
        assertEquals(6, parts.length, "CSV should have 6 fields");

        long timestamp = Long.parseLong(parts[0]);
        assertTrue(timestamp > 0);

        String isin = parts[1];
        assertEquals(12, isin.length());

        double bidPrice = Double.parseDouble(parts[2]);
        assertTrue(bidPrice >= 100 && bidPrice <= 200);

        int bidSize = Integer.parseInt(parts[3]);
        assertTrue(bidSize >= 1000 && bidSize <= 5000);

        double askPrice = Double.parseDouble(parts[4]);
        assertTrue(askPrice >= 100 && askPrice <= 200);

        int askSize = Integer.parseInt(parts[5]);
        assertTrue(askSize >= 1000 && askSize <= 10000);
    }
}

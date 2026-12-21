package org.nordryd.veryeasy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class SumTest
{
    @ParameterizedTest
    @CsvSource({
            "5, 3, 2",
            "-9, -3, -6",
            "10, 7, 3"
    })
    public void testSum(int expected, int testNum1, int testNum2) {
        assertEquals(expected, Sum.sum(testNum1, testNum2));
    }
}

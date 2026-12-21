package org.nordryd;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class MainTest
{
    @Test
    public void testAdd() {
        assertEquals(4, Main.add(2, 2));
    }

    @ParameterizedTest
    @CsvSource({ "4, 2, 2", "5, 3, 2" })
    public void testAddParameterized(int expected, int testNum1, int testNum2) {
        assertEquals(expected, testNum1, testNum2);
    }
}

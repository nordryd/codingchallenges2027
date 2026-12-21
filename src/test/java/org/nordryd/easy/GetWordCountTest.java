package org.nordryd.easy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class GetWordCountTest
{
    @ParameterizedTest
    @CsvSource({
            "'Just an example here move along', 6",
            "'This is a test', 4",
            "'What an easy task, right', 5",
            "'once', 1"
    })
    public void testCountWords(String testString, int expected) {
        assertEquals(expected, GetWordCount.countWords(testString));
    }
}

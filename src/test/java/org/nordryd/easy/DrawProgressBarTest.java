package org.nordryd.easy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class DrawProgressBarTest
{
    @ParameterizedTest
    @CsvSource({
            "'----------', 0",
            "'----------', 5",
            "'#---------', 10",
            "'##--------', 20",
            "'###-------', 30",
            "'####------', 40",
            "'####------', 49",
            "'#####-----', 50",
            "'#####-----', 51",
            "'######----', 60",
            "'#######---', 70",
            "'########--', 80",
            "'#########-', 90",
            "'##########', 100",
            "'##########', 101",
            "'##########', 1000"
    })
    public void testProgressBar(String expected, int percent) {
        assertEquals(expected, DrawProgressBar.progressBar(percent));
    }
}

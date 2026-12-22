package org.nordryd.easy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.params.provider.Arguments.arguments;

import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.nordryd.easy.TotalTaskMinutes.TaskEntry;

public class TotalTaskMinutesTest
{
    static Stream<Arguments> testTotalMinutesProvider() {
        return Stream.of(arguments(12, true, new TaskEntry[] {
                new TaskEntry(5, false),
                new TaskEntry(7, true)
        }), arguments(5, false, new TaskEntry[] {
                new TaskEntry(5, false),
                new TaskEntry(7, true)
        }), arguments(0, false, new TaskEntry[] {}));
    }

    static Stream<Arguments> testTotalMinutesProviderOverload() {
        return Stream.of(arguments(12, new TaskEntry[] {
                new TaskEntry(5, false),
                new TaskEntry(7, true)
        }), arguments(12, new TaskEntry[] {
                new TaskEntry(5, false),
                new TaskEntry(7, true)
        }), arguments(0, new TaskEntry[] {}));
    }

    @ParameterizedTest
    @MethodSource("testTotalMinutesProvider")
    public void testTotalMinutes(int expectedTotal, boolean includePaused, TaskEntry[] testTaskEntries) {
        assertEquals(expectedTotal, TotalTaskMinutes.totalMinutes(testTaskEntries, includePaused));
    }

    @ParameterizedTest
    @MethodSource("testTotalMinutesProviderOverload")
    public void testTotalMinutesOverload(int expectedTotal, TaskEntry[] testTaskEntries) {
        assertEquals(expectedTotal, TotalTaskMinutes.totalMinutes(testTaskEntries));
    }
}

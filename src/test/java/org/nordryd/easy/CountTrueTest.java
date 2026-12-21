package org.nordryd.easy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.params.provider.Arguments.arguments;

import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class CountTrueTest
{
    static Stream<Arguments> testCountTrueProvider() {
        return Stream.of(arguments("0", new boolean[] {}), arguments("0", new boolean[] { false }),
                arguments("1", new boolean[] { true }), arguments("2", new boolean[] {
                        true,
                        false,
                        false,
                        true,
                        false
                }), arguments("0", new boolean[] {
                        false,
                        false,
                        false,
                        false
                }));
    }

    @ParameterizedTest
    @MethodSource("testCountTrueProvider")
    public void testCountTrue(int expected, boolean[] testBooleans) {
        assertEquals(expected, CountTrue.countTrue(testBooleans));
    }
}

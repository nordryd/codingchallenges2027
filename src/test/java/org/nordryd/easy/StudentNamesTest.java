package org.nordryd.easy;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.params.provider.Arguments.arguments;

import java.util.Map;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class StudentNamesTest
{
    static Stream<Arguments> testGetStudentNamesProvider() {
        return Stream.of(arguments(new String[] {
                "Becky",
                "John",
                "Steve"
        }, Map.of("Student 1", "Steve", "Student 2", "Becky", "Student 3", "John")));
    }

    @ParameterizedTest
    @MethodSource("testGetStudentNamesProvider")
    public void testGetStudentNames(String[] expected, Map<String, String> testStudents) {
        assertArrayEquals(expected, StudentNames.getStudentNames(testStudents));
    }
}

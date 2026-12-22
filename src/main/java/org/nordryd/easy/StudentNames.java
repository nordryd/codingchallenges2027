package org.nordryd.easy;

import java.util.Map;

public class StudentNames
{
    public static String[] getStudentNames(Map<String, String> students) {
        return students.values().stream().sorted().toArray(String[]::new);
    }
}

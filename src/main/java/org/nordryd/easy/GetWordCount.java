package org.nordryd.easy;

public class GetWordCount
{
    public static int countWords(String string) {
        return string.split(" ").length;
    }
}

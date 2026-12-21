package org.nordryd.easy;

public class CountTrue
{
    public static int countTrue(boolean[] booleans) {
        int count = 0;
        for (boolean bool : booleans) {
            if (bool) {
                count++;
            }
        }
        return count;
    }
}

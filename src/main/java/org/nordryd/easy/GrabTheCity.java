package org.nordryd.easy;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class GrabTheCity
{
    // This does not seem to work on my end though it works for others? Weird.
    public static String grabCity(String str) {
        Pattern pattern = Pattern.compile("\\[([a-zA-Z ]+)\\]");
        Matcher matcher = pattern.matcher(str);
        String city = null;
        while (matcher.find()) {
            city = matcher.group(1);
        }
        return city;

    }
}

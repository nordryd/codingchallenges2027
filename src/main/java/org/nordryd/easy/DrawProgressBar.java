package org.nordryd.easy;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class DrawProgressBar
{
    private static final int MAX_PERCENT = 100;
    private static final int PROGRESS_BAR_LENGTH = 10;
    private static final String PROG_BAR_SLOT_FILLED = "#";
    private static final String PROG_BAR_SLOT_EMPTY = "-";

    // My solution
    public static String progressBar(final int percent) {
        int slotsToFill = Math.min(percent, MAX_PERCENT) / PROGRESS_BAR_LENGTH;
        return IntStream.range(0, PROGRESS_BAR_LENGTH)
                .mapToObj(slot -> slot < slotsToFill ? PROG_BAR_SLOT_FILLED : PROG_BAR_SLOT_EMPTY).collect(Collectors.joining());
    }

    // Cleaner Solution changed to fit with constants
    public static String progressBarCleaner(int percent) {
        int progress = Math.min(percent, MAX_PERCENT) / PROGRESS_BAR_LENGTH;
        int left = PROGRESS_BAR_LENGTH - progress;

        return PROG_BAR_SLOT_FILLED.repeat(progress) + PROG_BAR_SLOT_EMPTY.repeat(left);
    }
}

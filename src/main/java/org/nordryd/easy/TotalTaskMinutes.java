package org.nordryd.easy;

import java.util.Arrays;

public class TotalTaskMinutes
{
    // My Solution
    public static int totalMinutes(TaskEntry[] tasks, boolean includePaused) {
        return includePaused ?
                Arrays.stream(tasks).mapToInt(TaskEntry::minutes).sum() :
                Arrays.stream(tasks).filter(task -> !task.paused).mapToInt(TaskEntry::minutes).sum();
    }

    public static int totalMinutes(TaskEntry[] tasks) {
        return totalMinutes(tasks, true);
    }

    // Cleaner Solution using more native functionality
    public static int totalMinutesCleaner(TaskEntry[] tasks, boolean includePaused) {
        int total = 0;
        for (TaskEntry task : tasks) {
            if (includePaused || !task.paused) {
                total += task.minutes;
            }
        }
        return total;
    }

    public record TaskEntry(int minutes, boolean paused)
    {}
}

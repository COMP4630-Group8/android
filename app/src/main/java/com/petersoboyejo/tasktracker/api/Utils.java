package com.petersoboyejo.tasktracker.api;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Utils {
    public static long getDaysAgo(LocalDate ld) {
        LocalDate today = LocalDate.now();
        return ChronoUnit.DAYS.between(ld, today);
    }
}

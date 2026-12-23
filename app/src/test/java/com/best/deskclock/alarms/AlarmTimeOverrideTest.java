// SPDX-License-Identifier: GPL-3.0-only

package com.best.deskclock.alarms;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.util.Calendar;
import java.util.TimeZone;

public class AlarmTimeOverrideTest {

    @Test
    public void earlyOverrideConsumesOriginalOccurrenceDay() {
        // Arrange
        Calendar earlyFiringTime = at(5, 6, 45, 0);
        Calendar originalDayEnd = at(5, 23, 59, 59);

        // Act
        Calendar reference = AlarmTimeOverride.getRecurrenceReference(originalDayEnd, earlyFiringTime);

        // Assert
        assertEquals(originalDayEnd, reference);
        assertTrue(reference.after(at(5, 7, 30, 0)));
    }

    @Test
    public void lateOverrideStillConsumesOriginalOccurrenceDay() {
        // Arrange
        Calendar lateFiringTime = at(5, 9, 0, 0);
        Calendar originalDayEnd = at(5, 23, 59, 59);

        // Act
        Calendar reference = AlarmTimeOverride.getRecurrenceReference(originalDayEnd, lateFiringTime);

        // Assert
        assertEquals(originalDayEnd, reference);
    }

    @Test
    public void overrideHandledAfterMidnightUsesCurrentTimeForRecurrence() {
        // Arrange
        Calendar currentTime = at(6, 9, 0, 0);
        Calendar originalDayEnd = at(5, 23, 59, 59);

        // Act
        Calendar reference = AlarmTimeOverride.getRecurrenceReference(originalDayEnd, currentTime);

        // Assert
        assertEquals(currentTime, reference);
    }

    @Test
    public void undoRestoresRegularTimeOnOriginalDayWhenStillFuture() {
        // Arrange
        Calendar currentTime = at(5, 6, 45, 0);
        Calendar originalDayEnd = at(5, 23, 59, 59);

        // Act
        Calendar regularTime = AlarmTimeOverride.getFutureRegularTime(originalDayEnd, 7, 30, currentTime);

        // Assert
        assertEquals(at(5, 7, 30, 0), regularTime);
    }

    @Test
    public void undoFallsBackWhenRegularTimeHasPassed() {
        // Arrange
        Calendar currentTime = at(5, 8, 0, 0);
        Calendar originalDayEnd = at(5, 23, 59, 59);

        // Act
        Calendar regularTime = AlarmTimeOverride.getFutureRegularTime(originalDayEnd, 7, 30, currentTime);

        // Assert
        assertNull(regularTime);
    }

    @Test
    public void undoFallsBackWhenRegularTimeIsExactlyNow() {
        // Arrange
        Calendar currentTime = at(5, 7, 30, 0);
        Calendar originalDayEnd = at(5, 23, 59, 59);

        // Act
        Calendar regularTime = AlarmTimeOverride.getFutureRegularTime(originalDayEnd, 7, 30, currentTime);

        // Assert
        assertNull(regularTime);
    }

    private static Calendar at(int day, int hour, int minute, int second) {
        Calendar time = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        time.clear();
        time.set(2026, Calendar.JANUARY, day, hour, minute, second);
        return time;
    }
}

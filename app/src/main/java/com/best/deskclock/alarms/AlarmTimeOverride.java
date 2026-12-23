// SPDX-License-Identifier: GPL-3.0-only

package com.best.deskclock.alarms;

import java.util.Calendar;

final class AlarmTimeOverride {

    private AlarmTimeOverride() {
    }

    static Calendar getRecurrenceReference(Calendar originalOccurrenceDayEnd, Calendar now) {
        // The override consumes the entire original occurrence, even if it rang early or was snoozed past midnight.
        return now.after(originalOccurrenceDayEnd) ? now : originalOccurrenceDayEnd;
    }

    /** Returns the time undo can restore, or null if undo must advance the series from now. */
    static Calendar getFutureRegularTime(Calendar originalOccurrenceDayEnd, int hour, int minute, Calendar now) {
        Calendar regularTime = (Calendar) originalOccurrenceDayEnd.clone();
        regularTime.set(Calendar.HOUR_OF_DAY, hour);
        regularTime.set(Calendar.MINUTE, minute);
        regularTime.set(Calendar.SECOND, 0);
        return regularTime.after(now) ? regularTime : null;
    }
}

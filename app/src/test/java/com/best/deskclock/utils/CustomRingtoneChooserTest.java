// SPDX-License-Identifier: GPL-3.0-only

package com.best.deskclock.utils;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import java.util.List;
import java.util.Random;

public class CustomRingtoneChooserTest {

    private static final String DEFAULT_RINGTONE = "content://settings/alarm_alert";
    private static final String PREVIOUS_RINGTONE = "content://ringtones/previous";
    private static final String FIRST_RINGTONE = "content://ringtones/first";
    private static final String SECOND_RINGTONE = "content://ringtones/second";

    @Test
    public void excludesPreviousRingtoneWhenAnotherIsEligible() {
        // Arrange
        List<String> eligibleRingtones = List.of(PREVIOUS_RINGTONE, FIRST_RINGTONE);

        // Act
        String selection = CustomRingtoneChooser.choose(eligibleRingtones, PREVIOUS_RINGTONE, DEFAULT_RINGTONE, randomAt(1, 0));

        // Assert
        assertEquals(FIRST_RINGTONE, selection);
    }

    @Test
    public void excludesEveryCopyOfPreviousRingtone() {
        // Arrange
        List<String> eligibleRingtones = List.of(PREVIOUS_RINGTONE, FIRST_RINGTONE, PREVIOUS_RINGTONE, SECOND_RINGTONE);

        // Act
        String first = CustomRingtoneChooser.choose(eligibleRingtones, PREVIOUS_RINGTONE, DEFAULT_RINGTONE, randomAt(2, 0));
        String second = CustomRingtoneChooser.choose(eligibleRingtones, PREVIOUS_RINGTONE, DEFAULT_RINGTONE, randomAt(2, 1));

        // Assert
        assertEquals(FIRST_RINGTONE, first);
        assertEquals(SECOND_RINGTONE, second);
    }

    @Test
    public void repeatsPreviousRingtoneWhenItIsTheOnlyEligibleRingtone() {
        // Arrange
        List<String> eligibleRingtones = List.of(PREVIOUS_RINGTONE);

        // Act
        String selection = CustomRingtoneChooser.choose(eligibleRingtones, PREVIOUS_RINGTONE, DEFAULT_RINGTONE, new Random(0));

        // Assert
        assertEquals(PREVIOUS_RINGTONE, selection);
    }

    @Test
    public void usesDefaultWhenNoRingtonesAreEligible() {
        // Arrange
        List<String> eligibleRingtones = List.of();

        // Act
        String selection = CustomRingtoneChooser.choose(eligibleRingtones, PREVIOUS_RINGTONE, DEFAULT_RINGTONE, new Random(0));

        // Assert
        assertEquals(DEFAULT_RINGTONE, selection);
    }

    @Test
    public void firstSelectionCanChooseEitherEligibleRingtone() {
        // Arrange
        List<String> eligibleRingtones = List.of(FIRST_RINGTONE, SECOND_RINGTONE);

        // Act
        String first = CustomRingtoneChooser.choose(eligibleRingtones, null, DEFAULT_RINGTONE, randomAt(2, 0));
        String second = CustomRingtoneChooser.choose(eligibleRingtones, null, DEFAULT_RINGTONE, randomAt(2, 1));

        // Assert
        assertEquals(FIRST_RINGTONE, first);
        assertEquals(SECOND_RINGTONE, second);
    }

    private static Random randomAt(int expectedBound, int index) {
        return new Random() {
            @Override
            public int nextInt(int bound) {
                assertEquals(expectedBound, bound);
                return index;
            }
        };
    }
}

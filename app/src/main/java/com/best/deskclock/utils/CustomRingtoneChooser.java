// SPDX-License-Identifier: GPL-3.0-only

package com.best.deskclock.utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

final class CustomRingtoneChooser {

    private CustomRingtoneChooser() {
    }

    static <T> T choose(List<T> eligibleRingtones, T previousRingtone, T defaultRingtone, Random random) {
        if (eligibleRingtones.isEmpty()) {
            return defaultRingtone;
        }

        List<T> candidates = eligibleRingtones;
        if (previousRingtone != null) {
            candidates = new ArrayList<>(eligibleRingtones);
            candidates.removeAll(Collections.singleton(previousRingtone));
            if (candidates.isEmpty()) {
                return previousRingtone;
            }
        }

        return candidates.get(random.nextInt(candidates.size()));
    }
}

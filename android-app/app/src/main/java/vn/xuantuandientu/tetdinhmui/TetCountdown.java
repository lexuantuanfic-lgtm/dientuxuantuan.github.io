package vn.xuantuandientu.tetdinhmui;

import java.time.Duration;
import java.time.Instant;

final class TetCountdown {
    private static final Instant TET_START = Instant.parse("2027-02-05T17:00:00Z");

    private TetCountdown() {}

    static Parts at(Instant now) {
        long seconds = Math.max(0, Duration.between(now, TET_START).getSeconds());
        long days = seconds / 86_400;
        long hours = (seconds % 86_400) / 3_600;
        long minutes = (seconds % 3_600) / 60;
        long remainingSeconds = seconds % 60;
        return new Parts(days, hours, minutes, remainingSeconds, seconds == 0);
    }

    static Parts now() {
        return at(Instant.now());
    }

    static final class Parts {
        final long days;
        final long hours;
        final long minutes;
        final long seconds;
        final boolean newYear;

        Parts(long days, long hours, long minutes, long seconds, boolean newYear) {
            this.days = days;
            this.hours = hours;
            this.minutes = minutes;
            this.seconds = seconds;
            this.newYear = newYear;
        }

        String formatted() {
            return String.format(java.util.Locale.ROOT, "%02d:%02d:%02d:%02d",
                    days, hours, minutes, seconds);
        }
    }
}

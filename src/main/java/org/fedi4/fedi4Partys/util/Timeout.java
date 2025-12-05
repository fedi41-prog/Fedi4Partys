package org.fedi4.fedi4Partys.util;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class Timeout {
    private Instant start;
    private long timeoutSeconds;

    public Timeout(long timeoutSeconds) {
        start = Instant.now();
        this.timeoutSeconds = timeoutSeconds;
    }

    public boolean active() {
        return ChronoUnit.SECONDS.between(Instant.now(), start) <= timeoutSeconds;
    }
}

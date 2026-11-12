package pl.edu.agh.kis.pz1;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;

public class Main {
    Clock clock = Clock.fixed(
            Instant.parse("2026-10-20T12:00:00Z"), ZoneOffset.UTC);
    LocalDate today = LocalDate.now(clock);

    
}

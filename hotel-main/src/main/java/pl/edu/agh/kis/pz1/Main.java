package pl.edu.agh.kis.pz1;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Clock clock = Clock.fixed(
                Instant.parse("2026-10-20T12:00:00Z"), ZoneOffset.UTC);
        LocalDate today = LocalDate.now(clock);

        Scanner scanner = new Scanner(System.in);
        //if no csv: TODO: later do the csv
        Hotel hotel = new Hotel(50, 3, 90);

        boolean endcode=true;
        CommandRegistry cr = new CommandRegistry();
        cr.legal_commands(hotel);
        while(scanner.hasNextLine() && endcode)
        {
            String line = scanner.nextLine().strip();
            if(line.isEmpty())continue;
            Command command = cr.create(line);
            endcode = command.execute();
        }
    }
}

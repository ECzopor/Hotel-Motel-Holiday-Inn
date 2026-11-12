package pl.edu.agh.kis.pz1;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Scanner;

public class Main {
    Clock clock = Clock.fixed(
            Instant.parse("2026-10-20T12:00:00Z"), ZoneOffset.UTC);
    LocalDate today = LocalDate.now(clock);

    Scanner scanner = new Scanner(System.in);
    //if no csv: TODO: later do the csv
    Hotel hotel = new Hotel(50, 3, 90, "Zielone-wzgórza");

    boolean endcode=true;
    CommandRegistry cr = new CommandRegistry();
    cr.legal_commands();
    while(scanner.hasNextLine() && endcode)
    {
        String line = scanner.nextLine();
        int space_id = line.indexOf(' ');
        String com = line.substring(0, space_id);
        String arguments = line.substring(space_id+1);
        Command command = cr.create(com);
        command.setter(arguments);
        endcode = command.execute();
    }



}

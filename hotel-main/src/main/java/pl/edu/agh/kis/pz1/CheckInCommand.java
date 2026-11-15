package pl.edu.agh.kis.pz1;


import java.lang.reflect.Array;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Scanner;

/**
 * INPUT FORMAT:
 * checkin -n <numer_of_room> -mg <main_guest> -og <other_guests> -d <starting_date> -nod <numer_of_days> -n <notes>
 * WHERE notes, other_guests and starting_date are optional
 */
public class CheckInCommand implements Command{
    Hotel hotel;
    CheckInCommand(Hotel h)
    {
        hotel = h;
    }

    public boolean execute()
    {
        System.out.println("Podaj numer pokoju: ");
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        scanner.nextLine();
        if(!hotel.get_rooms().contains(number))
        {
            throw new IllegalArgumentException("Musisz podać numer pokoju, który istnieje");
        }
        Room room = hotel.get_rooms().get(number);
        if(room.is_taken())
        {
            throw new IllegalArgumentException("Musisz podać numer pokoju, który jest wolny");
        }

        System.out.println("Podaj imię głównego gościa: ");
        String name = scanner.nextLine();
        if(name.isEmpty()) throw new IllegalArgumentException("Musisz podać imię głównego gościa");

        System.out.println("Podaj imiona innych gości odzielone spacją (Opcjonalne - jeżeli brak zostaw puste): ");
        String other_guests = scanner.nextLine().trim();
        ArrayList<String> other_list = new ArrayList<>();
        if(!other_guests.isEmpty())
        {
            String[] splited = other_guests.split("\\s+");
            other_list = new ArrayList<>(Arrays.asList(splited));
        }
        
        System.out.println("Podaj datę zakwaterowania [DD MM YYYY] (Opcjonalne - jeżeli brak przyjmuję datę dzisiejszą: ");
        String date_string = scanner.nextLine().trim();
        Clock clock = Clock.fixed(
                Instant.parse("2026-10-20T12:00:00Z"), ZoneOffset.UTC);
        LocalDate date = LocalDate.now(clock);;
        if(!date_string.isEmpty())
        {
            DateFormat formater = new SimpleDateFormat("dd MM yyyy");
            date = formater.parse(date_string);
        }

        int numer_of_days = scanner.nextInt();
        scanner.nextLine();
        if(!numer_of_days)
        {
            throw new IllegalArgumentException("Musisz podać liczbę dni pobytu");
        }

        String note = scanner.nextLine();

        room.reserve(name, other_list, date, numer_of_days, note);
    }
}

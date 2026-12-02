package pl.edu.agh.kis.pz1;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Command "checkin" - interactively reads all reservation data from standard input
 * (room number, main guest, other guests, date, number of days, notes)
 * and reserves the chosen room.
 */
public class CheckInCommand implements Command{
    Hotel hotel;
    CheckInCommand(Hotel h)
    {
        hotel = h;
    }
    @Override
    /**
     * Runs the check-in dialog. Repeats each question until the input is valid:
     * the room must exist and be free, guests must be given as "name surname",
     * an empty date means today, the number of days cannot be negative.
     *
     * @return {@code true} if the reservation succeeded (the application keeps running),
     *         {@code false} otherwise
     * @throws IllegalArgumentException if {@link Room#reserve} rejects the reservation
     *         (e.g. date in the future or too many guests for the room)
     */
    public boolean execute()
    {
        System.out.println("Podaj numer pokoju: ");
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        scanner.nextLine();
        while(!hotel.get_rooms().contains(number) || hotel.get_rooms().get(number).is_taken())
        {
            System.out.println("Musisz podać numer pokoju, który istnieje i jest wolny");
            System.out.println("Podaj numer pokoju: ");
            number = scanner.nextInt();
            scanner.nextLine();

        }
        Room room = hotel.get_rooms().get(number);


        System.out.println("Podaj <imię naziwsko> głównego gościa: ");
        String str = scanner.nextLine().trim();
        while(!str.contains(" "))
        {
            System.out.println("Musisz podać imię oraz nazwisko głównego gościa: ");
            System.out.println("Podaj <imię naziwsko> głównego gościa: ");
             str = scanner.nextLine().trim();
        }
        int space_id = str.indexOf(" ");
        String name = str.substring(0, space_id);
        String surname = str.substring(space_id+1);
        Guest main_guest = new Guest(name, surname);


        System.out.println("Podaj liczbę innych gości(Opcjonalne - jeżeli brak wstaw 0): ");
        int number_of_others = scanner.nextInt();
        scanner.nextLine();
        ArrayList<Guest> other_list = new ArrayList<>();
        while(number_of_others != 0)
        {
            System.out.println("Podaj <imię naziwsko> gościa: ");
            String guest = scanner.nextLine().trim();
            while(!guest.contains(" "))
            {
                System.out.println("Musisz podać imię oraz nazwisko głównego gościa: ");
                guest = scanner.nextLine().trim();
            }

            space_id = guest.indexOf(" ");
            name = guest.substring(0, space_id);
            surname = guest.substring(space_id+1);
            Guest other_guest = new Guest(name, surname);
            other_list.add(other_guest);
            number_of_others--;
        }


        LocalDate date = LocalDate.now();
        while(true)
        {
            System.out.println("Podaj datę zakwaterowania [DD MM YYYY] (Opcjonalne - jeżeli brak przyjmuję datę dzisiejszą: ");
            String date_string = scanner.nextLine().trim();

            if(date_string.isEmpty())break;
            try{
                date = LocalDate.parse(date_string);
                break;
            }
            catch(DateTimeParseException e)
            {
                System.out.println("Niepoprawny format daty. Użyj [dd MM yyyy]");
            }

        }

        System.out.println("Podaj dodatnią liczbę dni pobytu: ");
        int numer_of_days = scanner.nextInt();
        scanner.nextLine();
        while(numer_of_days < 0)
        {
            System.out.println("Musisz podać dodatnią liczbę dni pobytu");
            System.out.println("Podaj dodatnią liczbę dni pobytu: ");
            numer_of_days = scanner.nextInt();
            scanner.nextLine();
        }

        System.out.println("Podaj notatki do rezerwacji: ");
        String note = scanner.nextLine();
         if (room.reserve(main_guest, other_list, date, numer_of_days, note))
         {
             System.out.println("Reserwacja wykonana pomyślnie:]");
             return true;
         }
         return false;
    }
}

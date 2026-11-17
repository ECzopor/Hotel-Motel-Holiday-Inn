package pl.edu.agh.kis.pz1;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.time.temporal.ChronoUnit;import java.util.List;

public class Stay {
    Guest main_guest;
    ArrayList<Guest> other_guests; //this one is optional
    LocalDate starting_date;
    int numer_of_days;
    String notes; //opional

    Stay(Guest mg, ArrayList<Guest> og, LocalDate d, int nod, String n)
    {
        main_guest = mg;
        other_guests = og;
        starting_date = d;
        numer_of_days = nod;
        notes = n;
    }
    public String get_guest_info()
    {
        String ls_of_guests = "";
        if(other_guests == null || other_guests.isEmpty())
        {
            ls_of_guests = "-";
        }
        else
        {
            for(Guest g : other_guests)
            {
                ls_of_guests += g.get_info() + " ";
            }
        }
        return " main guest: " + main_guest.get_info() + " others: " + ls_of_guests.trim();
    }

    public String get_just_guest_and_date_info()
    {
        LocalDate end_date = starting_date.plusDays(numer_of_days);
        return get_guest_info() + " starting date: " + starting_date + " end date: " +end_date;
    }

    public String get_full_info()
    {
        return get_guest_info() + " starting date: " + starting_date + " number of days: " +numer_of_days + " notes: " + notes;
    }
    public int get_real_number_of_days()
    {
        Clock clock = Clock.fixed(Instant.parse("2026-10-20T12:00:00Z"), ZoneOffset.UTC);
        LocalDate date = LocalDate.now(clock);
        if (starting_date.isAfter(date)){
            throw new IllegalArgumentException("nie moze byc ujemnego okresu");
        }
        else if (starting_date.isEqual(date))
        {
            return 0;
        }
        return (int) ChronoUnit.DAYS.between(starting_date, date);
    }

    public ArrayList<String> get_info_for_csv()
    {
        ArrayList<String> list = new ArrayList<>();

        list.add(main_guest.get_info());
        String str = "";
        if(other_guests != null && !other_guests.isEmpty())
        {
            for(Guest g : other_guests)
            {
                str += g.get_info() + ";";
            }
            str = str.substring(0, str.length()-1);
        }
        list.add(str);
        list.add(starting_date.toString());
        list.add(Integer.toString(numer_of_days));
        list.add(notes);

        return list;
    }
}

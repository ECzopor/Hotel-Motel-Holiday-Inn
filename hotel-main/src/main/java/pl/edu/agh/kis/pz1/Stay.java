
package pl.edu.agh.kis.pz1;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.time.temporal.ChronoUnit;import java.util.List;
import java.util.Objects;

/**
 * A stay (reservation) in a room: main guest, optional other guests,
 * starting date, planned number of days and optional notes.
 */
public class Stay {
    Guest main_guest;
    ArrayList<Guest> other_guests; //this one is optional
    LocalDate starting_date;
    int numer_of_days;
    String notes; //opional

    /***
     * Constructor for Stay
     * @param mg - main guest
     * @param og - other guest, the array is empty if there are no other guests
     * @param d - starting date of the stay
     * @param nod - number of days of the stay (might be different to the actual checkout date)
     * @param n - note about the visit (if none it's an empty stirng
     */
    Stay(Guest mg, ArrayList<Guest> og, LocalDate d, int nod, String n)
    {
        main_guest = mg;
        other_guests = og;
        starting_date = d;
        numer_of_days = nod;
        notes = n;
    }

    /***
     * Getter for data for "view command"
     * @return Stirng with info about main guets, other guests, starting date, number of days of stay, notes
     */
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

    /***
     * Getter for data for "list" command
     * @return Stirng with info about main guets, other guests, and starting date
     */
    public String get_just_guest_and_date_info()
    {
        LocalDate end_date = starting_date.plusDays(numer_of_days);
        return get_guest_info() + " starting date: " + starting_date + " end date: " +end_date;
    }

    /***
     * Getter for data for "view" command
     * @return Stirng with info about main guets, other guests, starting date, number of days of stay, notes
     */
    public String get_full_info()
    {
        return get_guest_info() + " starting date: " + starting_date + " number of days: " +numer_of_days + " notes: " + notes;
    }

    /***
     * Overload of function get_real_number_of_days mostly used for tests
     * @param clock - frezzed date and time
     * @return int - the real number of days based on the starting_date of the stay and the date of checkout (during the "checkout" command)
     */
    public int get_real_number_of_days(Clock clock)
    {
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

    /***
     * Computes the real number of days of stay
     * @return int - the real number of days based on the starting_date of the stay and the date of checkout (during the "checkout" command)
     */
    public int get_real_number_of_days()
    {
        return get_real_number_of_days(Clock.systemDefaultZone());
    }

    /***
     * Function for preparing data for csv save
     * @return {@code ArrayList<String>} an array fo string with info about the stay in correct format for csv
     */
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

    /**
     * Compares stays by all fields.
     * @param o - object to compare with
     * @return {@code true} if both stays are equal
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Stay stay = (Stay) o;
        return numer_of_days == stay.numer_of_days && Objects.equals(main_guest, stay.main_guest) && Objects.equals(other_guests, stay.other_guests) && Objects.equals(starting_date, stay.starting_date) && Objects.equals(notes, stay.notes);
    }

    /**
     * Hash code consistent with {@link #equals(Object)}.
     * @return hash code of the stay
     */
    @Override
    public int hashCode() {
        return Objects.hash(main_guest, other_guests, starting_date, numer_of_days, notes);
    }
}
 
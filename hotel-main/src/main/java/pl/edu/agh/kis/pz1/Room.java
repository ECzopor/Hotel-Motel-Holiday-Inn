
package pl.edu.agh.kis.pz1;
import java.time.LocalDate;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
import java.util.Objects;

/**
 * A single hotel room: its number, description, price for one day (in grosz),
 * maximum capacity and the current {@link Stay} ({@code null} if the room is free).
 */
public class Room {
    Hotel hotel;
    int number;
    String desc;
    int price_for_one_day;
    int max_capacity;
    Stay stay;

    /***
     * Constructor for when the CSV is not provided; fired by Hotel
     * @param num - number id of the room
     * @param cap - max capacity of the room (how many poeple can stay in it)
     * @param p - price for one day in Grosz (POLISH CURRENCY)
     */
    Room(int num, int cap, int p)
    {
        number = num;
        max_capacity =cap;
        price_for_one_day=p;
        desc="";
        stay = null;
    }

    /***
     * Constructor for when CSV is provided
     * @param num - number id of the room
     * @param cap - max capacity of the room (how many poeple can stay in in)
     * @param p - price for one day in Grosz (POLISH CURRENCY)
     * @param d - descibtion of the room
     */
    Room(int num, int cap, int p, String d)
    {
        number = num;
        max_capacity =cap;
        price_for_one_day=p;
        desc=d;
        stay = null;

    }

    /***
     * Getter for price for one day in GROSZ.
     * @return int - price for one day in GROSZ
     */
    public int get_price_for_day()
    {
        return price_for_one_day;
    }

    /***
     * Computes the price for one visit in GROSZ, based on the current day (NOT THE stay.numer_of_days)!
     * @return int - price for the whole visit
     */
    public int get_price_for_visit()
    {
        if(stay != null)return price_for_one_day*stay.get_real_number_of_days();
        else return 0;
    }

    /***
     * Printing format for the "view" command.
     * @return String consisting of number id of the room, describtion of the room, price for one day, max capacity of the room, and if the room is full also the information about the stay
     */
    public String get_full_info()
    {
        String end ="";
        if (stay != null)
        {
            end = " " + stay.get_full_info();
        }
        return "number: " +number + ", desc: " + desc + ", price for one day: " + price_for_one_day + ", max capacity: " + max_capacity + end;
    }

    /***
     * Prining format for "list" commmand
     * @return String that contains number of the room, room's status, guest and date info of the stay if room is taken
     */
    public String get_listing_info()
    {
        String str = Integer.toString(number);
        if (is_taken())
        {
            str += " zajety " + stay.get_just_guest_and_date_info();
        }
        else str += " wolny";
        return str;
    }

    /***
     * Function that returns room's state.
     * @return "true" if the room is taken, and "false" if its free.
     */
    public boolean is_taken()
    {
        return stay != null;
    }

    /***
     * Function for reserving the room. If the given room is already taken it throws an exception. If the max capacity of the room is smaller than the number of guests inputet it throws an exepction.
     * @param name - main guest
     * @param other_list - other guests (if there are no other guests but main the list is empty)
     * @param date - starting date of the visit
     * @param numer_of_days - number of days the visit might last (it might last longer or shorter - it depends on the checkout date)
     * @param note - reservation note (if the user did not put anything it is "")
     * @return boolean value: "true" if the reservation succeded
     */
    public boolean reserve(Guest name, ArrayList<Guest> other_list, LocalDate date, int numer_of_days,String note)
    {
        if (date.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Data zameldowania nie może być w przyszłości.");
        }
        if(stay != null) throw new IllegalArgumentException("Wybrany pokój już jest zajęty");
        if(other_list.size()+1 > max_capacity) throw new IllegalArgumentException("Wybrany pokój jest za mały.");
        stay = new Stay(name, other_list, date, numer_of_days, note);
        return true;
    }

    /***
     * Function to make the room free
     */
    public void free_the_room(){
        stay = null;
    }

    /***
     * Function for prepering data for csv save
     * @return String[] an array fo string with info about the room and stay in correct format for csv(if the room is free the part of the array for stay data is full of empty string "")
     */
    public String[] get_info_for_csv()
    {
        ArrayList<String> arr = new ArrayList<>(List.of(Integer.toString(number), Integer.toString(max_capacity), Integer.toString(price_for_one_day), desc));
        if (stay != null) arr.addAll(stay.get_info_for_csv());
        else Collections.addAll(arr, "", "", "","", "");
        return arr.toArray(new String[0]);
    }

    /**
     * Compares rooms by all fields (number, price, capacity, hotel, description and stay).
     * @param o - object to compare with
     * @return {@code true} if both rooms are equal
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Room room = (Room) o;
        return number == room.number && price_for_one_day == room.price_for_one_day && max_capacity == room.max_capacity && Objects.equals(hotel, room.hotel) && Objects.equals(desc, room.desc) && Objects.equals(stay, room.stay);
    }

    /**
     * Hash code consistent with {@link #equals(Object)}.
     * @return hash code of the room
     */
    @Override
    public int hashCode() {
        return Objects.hash(hotel, number, desc, price_for_one_day, max_capacity, stay);
    }
}
 

package pl.edu.agh.kis.pz1;

import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

import static java.lang.Math.pow;

/**
 * The hotel: a set of floors with the same number of rooms on each floor.
 * Rooms are stored in a {@code MyMap<Integer, Room>} keyed by room number.
 */
public class Hotel {
    private int number_of_rooms;
    private int number_of_floors;
    MyMap<Integer, Room> rooms;

    /**
     * Default constructor if CSV is not provided; the max_capacity of each room is the same as the floor the room is located on;
     * the price is considered to be the base times the capacity; desc of each room is an empty string;
     * the whole hotel is considered to have no guests at start.
     *
     * @param r - number of rooms per floor in the hotel
     * @param f - number of floors in the hotel
     * @param base - base price of the room for one person (in grosz)
     */
    Hotel (int r, int f, int base)
    {
        number_of_floors=f;
        number_of_rooms=r;
        rooms = new MyMap<>();

        for(int i =1; i <= number_of_floors; i++)
        {
            for(int j =1; j <= number_of_rooms; j++)
            {
                int num = i*(int)pow(10, String.valueOf(number_of_rooms).length()) + j;
                Room tmp_room = new Room(num, i, base*i);
                rooms.put(num, tmp_room);
            }
        }
    }
    /**
     * Constructor if CSV is provided
     * @param r - numeber of rooms in the hotel
     * @param f - number of floors in the hotel
     */
    Hotel (int r, int f)
    {
        number_of_floors=f;
        number_of_rooms=r;
        rooms = new MyMap<>();
    }
    /**
     * insert_room - function for inserting new rooms in hotel, used during the csv read
     * @param arr - an arr full of info about the Room and the stay (if the room is empty; that part of arr is full of "")
     */
    public void insert_room(String[] arr)
    {
        //room_id, max_capacity, price_for_one_day, desc, main_guest, other_guests, starting_date, numer_of_days, notes)
        int room_id = Integer.parseInt(arr[0]);
        int max_capacity= Integer.parseInt(arr[1]);
        int price_for_one_day= Integer.parseInt(arr[2]);
        String desc = arr[3];
        Room r = new Room(room_id, max_capacity, price_for_one_day, desc);

        //stay:
        if(!Objects.equals(arr[4], ""))
        {
            String[] ns =arr[4].trim().split(" ");
            if(ns.length != 2) throw new IllegalArgumentException("zły format imienia");
            Guest mg = new Guest(ns[0], ns[1]);

            ArrayList<String> s_arr = new ArrayList<>(Arrays.asList(arr[5].split(";")));
            ArrayList<Guest> g_arr = new ArrayList<>();
            for(String s : s_arr)
            {
                if(!Objects.equals(s, ""))
                {
                    String[] data =s.trim().split(" ");
                    if(data.length != 2) throw new IllegalArgumentException("zły format imienia");
                    Guest tmp_g = new Guest(data[0], data[1]);
                    g_arr.add(tmp_g);
                }
            }

            r.reserve(mg, g_arr, LocalDate.parse(arr[6]), Integer.parseInt(arr[7]), arr[8]);
        }

        rooms.put(room_id, r);

    }

    /***
     * Function for returning data for csv save
     * @return Array of strings (String[]) about the hotel (number of floors and rooms on each node)
     */
    public String[] get_info_for_csv()
    {
        return new String[]{Integer.toString(number_of_rooms), Integer.toString(number_of_floors)};
    }

    /***
     * Getter for {@code MyMap<Integer, Room>} rooms of the hotel
     * @return {@code MyMap<Integer, Room>} rooms
     */
    public MyMap<Integer, Room> get_rooms()
    {
        return rooms;
    }

    /**
     * Compares hotels by number of rooms, number of floors and all rooms.
     * @param o - object to compare with
     * @return {@code true} if both hotels are equal
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Hotel hotel = (Hotel) o;
        return number_of_rooms == hotel.number_of_rooms && number_of_floors == hotel.number_of_floors && Objects.equals(rooms, hotel.rooms);
    }

    /**
     * Hash code consistent with {@link #equals(Object)}.
     * @return hash code of the hotel
     */
    @Override
    public int hashCode() {
        return Objects.hash(number_of_rooms, number_of_floors, rooms);
    }
}
 
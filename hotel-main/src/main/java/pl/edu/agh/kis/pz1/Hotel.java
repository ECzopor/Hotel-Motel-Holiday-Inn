package pl.edu.agh.kis.pz1;

import java.math.BigDecimal;
import java.util.ArrayList;

import static java.lang.Math.pow;

public class Hotel {
    String name;
    private int number_of_rooms;
    private int number_of_floors;
    ArrayList<Room>taken_rooms;
    ArrayList<Room> free_rooms;
    MyMap<Integer, Room> rooms;

    /**
     * Default cosntructor if CSV is not provided; the max_capacity of each room is the same as the floor the room is located on; the price is considered to be the base times the capacity; desc of each room is an empty stirng; the whole hotel is considered to have no guests at start.
     * @param r - numeber of rooms in the hotel
     * @param f - number of floors in the hotel
     * @param base - price of the room for one person (in grosz)
     * @param n - name of the hotel
     */
    Hotel (int r, int f, int base, String n)
    {
        name = n;
        number_of_floors=f;
        number_of_rooms=r;
        rooms = new MyMap<>();
        taken_rooms = new ArrayList<>();
        free_rooms = new ArrayList<>();

        for(int i =1; i <= number_of_floors; i++)
        {
            for(int j =1; j <= number_of_rooms; j++)
            {
                int num = i*(int)pow(10, String.valueOf(number_of_rooms).length()) + j;
                Room tmp_room = new Room(num, i, base*i);
                rooms.put(num, tmp_room);
                free_rooms.add(tmp_room);
            }
        }
    }
    public MyMap<Integer, Room> get_rooms()
    {
        return rooms;
    }

    //bedzie potem jeszcze konstruktor hotela z csv
}

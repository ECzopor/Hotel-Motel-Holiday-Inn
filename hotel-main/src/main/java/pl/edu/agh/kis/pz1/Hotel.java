package pl.edu.agh.kis.pz1;

import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

import static java.lang.Math.pow;

public class Hotel {
    private int number_of_rooms;
    private int number_of_floors;
    MyMap<Integer, Room> rooms;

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
    Hotel (int r, int f)
    {
        number_of_floors=f;
        number_of_rooms=r;
        rooms = new MyMap<>();
    }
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
    public String[] get_info_for_csv()
    {
        return new String[]{Integer.toString(number_of_rooms), Integer.toString(number_of_floors)};
    }


    public MyMap<Integer, Room> get_rooms()
    {
        return rooms;
    }
}

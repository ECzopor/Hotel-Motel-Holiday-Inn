package pl.edu.agh.kis.pz1;
import java.time.LocalDate;
import java.util.ArrayList;import java.util.Collections;import java.util.List;

public class Room {
    Hotel hotel;
    int number;
    String desc;
    int price_for_one_day;
    int max_capacity;
    Stay stay;
    Room(int num, int cap, int p)
    {
        number = num;
        max_capacity =cap;
        price_for_one_day=p;
        desc="";
        stay = null;

    }
    Room(int num, int cap, int p, String d)
    {
        number = num;
        max_capacity =cap;
        price_for_one_day=p;
        desc=d;
        stay = null;

    }
    public int get_price_for_day()
    {
        return price_for_one_day;
    }
    public int get_price_for_visit()
    {
        if(stay != null)return price_for_one_day*stay.get_real_number_of_days();
        else return 0;
    }

    public String get_full_info()
    {
        String end ="";
        if (stay != null)
        {
            end = " " + stay.get_full_info();
        }
        return "number: " +number + ", desc: " + desc + ", price for one day: " + price_for_one_day + ", max capacity: " + max_capacity + end;
    }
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

    public boolean is_taken()
    {
        return stay != null;
    }
    public boolean reserve(Guest name, ArrayList<Guest> other_list, LocalDate date, int numer_of_days,String note)
    {
        if(other_list.size()+1 > max_capacity) throw new IllegalArgumentException("Wybrany pokój jest za mały.");
        stay = new Stay(name, other_list, date, numer_of_days, note);
        return true;
    }
    public void free_the_room(){
        stay = null;
    }
    public String[] get_info_for_csv()
    {
        ArrayList<String> arr = new ArrayList<>(List.of(Integer.toString(number), Integer.toString(max_capacity), Integer.toString(price_for_one_day), desc));
        if (stay != null) arr.addAll(stay.get_info_for_csv());
        else Collections.addAll(arr, "", "", "","", "");
        return arr.toArray(new String[0]);
    }
}

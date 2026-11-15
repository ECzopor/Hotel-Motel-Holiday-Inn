package pl.edu.agh.kis.pz1;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;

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
    public int get_price_for_day()
    {
        return price_for_one_day;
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
    public boolean is_taken()
    {
        return stay != null;
    }
    public void reserve(Guest name, ArrayList<Guest> other_list, LocalDate date, int numer_of_days,String note)
    {
        stay = new Stay(name, other_list, date, numer_of_days, note);
    }

}

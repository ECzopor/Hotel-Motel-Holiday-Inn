package pl.edu.agh.kis.pz1;
import java.math.BigDecimal;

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

}

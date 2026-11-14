package pl.edu.agh.kis.pz1;

public class PricesCommand implements Command{
    String hotel_name;
    MyMap<String, Hotel> list_of_hotels;

    PricesCommand(MyMap<String, Hotel> lh)
    {
        list_of_hotels = lh;
    }

    public boolean execute()
    {
        Hotel hotel = list_of_hotels.get(hotel_name);
        MyMap<Integer, Room> rooms = hotel.get_rooms();
        for(Integer k : rooms.keys())
        {
            Room room = rooms.get(k);
            System.out.println(k + " " + room.get_price_for_day());
        }
        return true;
    }
    public void setter(String str)
    {
        str = str.strip();
        hotel_name = str;
    }

}

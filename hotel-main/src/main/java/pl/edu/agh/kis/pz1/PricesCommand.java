package pl.edu.agh.kis.pz1;

public class PricesCommand implements Command{
    Hotel hotel;

    PricesCommand(Hotel h)
    {
        hotel = h;
    }

    @Override
    public boolean execute()
    {
        MyMap<Integer, Room> rooms = hotel.get_rooms();
        for(Integer k : rooms.keys())
        {
            Room room = rooms.get(k);
            System.out.println(k + " " + room.get_price_for_day());
        }
        return true;
    }
}

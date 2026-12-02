package pl.edu.agh.kis.pz1;
/**
 * Command "prices" - prints the price for one day (in grosz) of every room in the hotel.
 */
public class PricesCommand implements Command{
    Hotel hotel;

    PricesCommand(Hotel h)
    {
        hotel = h;
    }
    /**
     * Prints "room_number price_for_one_day" for every room.
     *
     * @return always {@code true}, the application keeps running
     */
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

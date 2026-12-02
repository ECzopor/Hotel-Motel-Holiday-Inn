package pl.edu.agh.kis.pz1;

/**
 * Command "list" - prints every room of the hotel with its status
 * (free / taken) and, for taken rooms, guest and date information.
 */
public class ListCommand implements Command{
    Hotel hotel;
    ListCommand(Hotel h)
    {
       hotel = h;
    }

    /**
     * Prints one line per room using {@link Room#get_listing_info()}.
     *
     * @return always {@code true}, the application keeps running
     */
    @Override
    public boolean execute()
    {
        for(int k : hotel.get_rooms().keys())
        {
            Room room = hotel.get_rooms().get(k);
            System.out.println(room.get_listing_info());
        }
        return true;
    }
}

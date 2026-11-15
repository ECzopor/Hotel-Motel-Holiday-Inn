package pl.edu.agh.kis.pz1;

public class ListCommand implements Command{
    Hotel hotel;
    ListCommand(Hotel h)
    {
       hotel = h;
    }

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

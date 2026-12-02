package pl.edu.agh.kis.pz1;

import java.util.Scanner;
/**
 * Command "view" - asks for a room number and prints full information about
 * that room (and its current stay, if the room is taken).
 */
public class ViewCommand implements Command{
    Hotel hotel;
    ViewCommand(Hotel h)
    {
        hotel =h;
    }

    /**
     * Reads a room number from standard input and prints {@link Room#get_full_info()}.
     *
     * @return always {@code true}, the application keeps running
     * @throws IllegalArgumentException if the room with the given number does not exist
     */
    @Override
    public boolean execute()
    {
        System.out.println("Podaj numer pokoju: ");
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        if(!hotel.get_rooms().contains(num))
        {
            throw new IllegalArgumentException("Musisz podać numer pokoju, który istnieje");
        }
        Room room = hotel.get_rooms().get(num);
        System.out.println(room.get_full_info());
        return true;
    }
}

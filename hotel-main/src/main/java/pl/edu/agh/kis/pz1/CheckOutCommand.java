package pl.edu.agh.kis.pz1;

import java.util.Scanner;

public class CheckOutCommand implements Command{
    Hotel hotel;
    CheckOutCommand(Hotel h)
    {
        hotel = h;
    }

    @Override
    public boolean execute()
    {
        System.out.println("Podaj numer pokoju: ");
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        scanner.nextLine();
        if(!hotel.get_rooms().contains(number))
        {
            throw new IllegalArgumentException("Musisz podać numer pokoju, który istnieje");
        }
        Room room = hotel.get_rooms().get(number);
        if(!room.is_taken())
        {
            throw new IllegalArgumentException("Musisz podać numer pokoju, który jest zajęty");
        }
        System.out.println("Należność za pobyt: " + room.get_price_for_visit());
        room.free_the_room();
        return true;
    }
}

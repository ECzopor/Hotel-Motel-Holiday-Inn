package pl.edu.agh.kis.pz1;

import java.util.Scanner;

public class ViewCommand implements Command{
    Hotel hotel;
    ViewCommand(Hotel h)
    {
        hotel =h;
    }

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

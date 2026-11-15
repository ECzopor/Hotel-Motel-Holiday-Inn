package pl.edu.agh.kis.pz1;
import java.util.ArrayList;
import java.util.Date;

public class Stay {
    Guest main_guest;
    ArrayList<Guest> other_guests; //this one is optional
    Date starting_date;
    int numer_of_days;
    String notes; //opional

    Stay(Guest mg, ArrayList<Guest> og, Date d, int nod, String n)
    {
        main_guest = mg;
        other_guests = og;
        starting_date = d;
        numer_of_days = nod;
        notes = n;
    }





    public String get_full_info()
    {
        return " ";
    }



}

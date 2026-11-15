package pl.edu.agh.kis.pz1;

public class Guest {
    String name;
    String surname;

    Guest(String n, String s)
    {
        name = n;
        surname = s;
    }
    public String get_info()
    {
        String str = name+" "+surname;
        return str.trim();
    }

}

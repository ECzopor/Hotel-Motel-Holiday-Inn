package pl.edu.agh.kis.pz1;

public class PricesCommand extends Command{
    String hotel_name;
    public boolean execute()
    {
        return true;
    }
    public void setter(String str)
    {
        str = str.strip().toLowerCase(java.util.Locale.ROOT);
        if(!str.contains(" "))throw IllegalArgumentException("Dodaktowe parametry w PricesCommand");
        hotel_name = str;
    }

}

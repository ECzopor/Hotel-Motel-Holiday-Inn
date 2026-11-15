package pl.edu.agh.kis.pz1;

public class ExitCommand implements Command{
    @Override
    public boolean execute() {
        System.out.println("Zamykanie aplikacji.");
        return false;
    }
}

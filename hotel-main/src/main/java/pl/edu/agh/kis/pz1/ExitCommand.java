package pl.edu.agh.kis.pz1;

/**
 * Command "exit" - ends the main loop of the application.
 */
public class ExitCommand implements Command{
    /**
     * Prints a closing message and signals the application to stop.
     *
     * @return always {@code false}, which stops the main loop
     */
    @Override
    public boolean execute() {
        System.out.println("Zamykanie aplikacji.");
        return false;
    }
}

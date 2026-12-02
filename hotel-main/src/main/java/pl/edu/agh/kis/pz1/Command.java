package pl.edu.agh.kis.pz1;
/**
 * Common interface for all user commands of the hotel application (Command pattern).
 * Each command is created by {@link CommandRegistry} and run in the main loop.
 */
public interface Command {
    /**
     * Executes the command.
     *
     * @return {@code true} if the application should keep running,
     *         {@code false} if it should stop (e.g. after "exit")
     */
    boolean execute();
}
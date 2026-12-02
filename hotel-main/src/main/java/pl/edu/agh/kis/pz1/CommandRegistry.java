package pl.edu.agh.kis.pz1;
/**
 * Registry of available commands. Maps a command name (case-insensitive)
 * to a factory that creates a new {@link Command} instance.
 */
public final class CommandRegistry {
    private final java.util.Map<String, java.util.function.Supplier<? extends Command>> factories =
            new java.util.HashMap<>();
    /**
     * Registers all commands supported by the application:
     * prices, view, checkin, checkout, list and exit.
     * @param h - hotel the commands will operate on
     */
    public void legal_commands(Hotel h)
    {
        register("prices", () -> new PricesCommand(h));
        register("view", () -> new ViewCommand(h));
        register("checkin", () -> new CheckInCommand(h));
        register("checkout", () -> new CheckOutCommand(h));
        register("list", () -> new ListCommand(h));
        register("exit", () -> new ExitCommand());
    }
    /**
     * Registers a new command under the given name.
     * @param name - name of the command (trimmed and converted to lower case)
     * @param factory - supplier creating a new instance of the command
     * @throws NullPointerException if factory is {@code null}
     * @throws IllegalArgumentException if the name is empty or already registered
     */
    public void register(String name,
                         java.util.function.Supplier<? extends Command> factory) {
        java.util.Objects.requireNonNull(factory, "factory");
        String key = normalize(name);
        if (factories.putIfAbsent(key, factory) != null) {
            throw new IllegalArgumentException("Powtórzona komenda: " + key);
        }
    }
    /**
     * Creates a new instance of the command with the given name.
     * @param name - name of the command (case-insensitive)
     * @return new command instance
     * @throws IllegalArgumentException if the name is empty or the command is unknown
     */

    public Command create(String name) {
        var factory = factories.get(normalize(name));
        if (factory == null) {
            throw new IllegalArgumentException("Nieznana komenda");
        }
        return java.util.Objects.requireNonNull(factory.get());
    }
    /**
     * Normalizes a command name: trims whitespace and converts to lower case.
     * @param name - raw command name
     * @return normalized name
     * @throws IllegalArgumentException if the name is {@code null} or blank
     */
    private static String normalize(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Pusta nazwa komendy");
        }
        return name.strip().toLowerCase(java.util.Locale.ROOT);
    }
}

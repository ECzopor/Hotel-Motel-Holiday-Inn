package pl.edu.agh.kis.pz1;

public final class CommandRegistry {
    private final java.util.Map<String, java.util.function.Supplier<? extends Command>> factories =
            new java.util.HashMap<>();

    public void legal_commands(Hotel h)
    {
        register("prices", () -> new PricesCommand(h));
        register("view", () -> new ViewCommand(h));
        register("checkin", () -> new CheckInCommand(h));
        register("checkout", () -> new CheckOutCommand(h));
        register("list", () -> new CheckOutCommand(h));
        register("exit", () -> new ExitCommand());
    }

    public void register(String name,
                         java.util.function.Supplier<? extends Command> factory) {
        java.util.Objects.requireNonNull(factory, "factory");
        String key = normalize(name);
        if (factories.putIfAbsent(key, factory) != null) {
            throw new IllegalArgumentException("Powtórzona komenda: " + key);
        }
    }

    public Command create(String name) {
        var factory = factories.get(normalize(name));
        if (factory == null) {
            throw new IllegalArgumentException("Nieznana komenda");
        }
        return java.util.Objects.requireNonNull(factory.get());
    }

    private static String normalize(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Pusta nazwa komendy");
        }
        return name.strip().toLowerCase(java.util.Locale.ROOT);
    }
}

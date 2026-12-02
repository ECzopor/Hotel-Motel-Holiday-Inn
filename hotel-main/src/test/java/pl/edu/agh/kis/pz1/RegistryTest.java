package pl.edu.agh.kis.pz1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RegistryTest {

    private Hotel hotel;
    private CommandRegistry registry;

    @BeforeEach
    public void setUp() {
        hotel = new Hotel(2, 1, 100);
        registry = new CommandRegistry();
        registry.legal_commands(hotel);
    }

    @Test
    public void testCreateRegisteredCommands() {
        Command pricesCmd = registry.create("prices");
        assertNotNull(pricesCmd);
        assertTrue(pricesCmd instanceof PricesCommand);

        Command exitCmd = registry.create("EXIT"); // Test normalizacji wielkości liter
        assertNotNull(exitCmd);
        assertTrue(exitCmd instanceof ExitCommand);

        Command checkInCmd = registry.create("  checkin  "); // Test normalizacji spacji (strip)
        assertNotNull(checkInCmd);
        assertTrue(checkInCmd instanceof CheckInCommand);
    }

    @Test
    public void testUnknownCommandThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            registry.create("unknown_command");
        });
        assertEquals("Nieznana komenda", exception.getMessage());
    }

    @Test
    public void testNullOrBlankCommandNameThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> registry.create(null));
        assertThrows(IllegalArgumentException.class, () -> registry.create("   "));
    }

    @Test
    public void testDuplicateCommandRegistrationThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            registry.register("exit", () -> new ExitCommand());
        });
        assertTrue(exception.getMessage().contains("Powtórzona komenda"));
    }

    @Test
    public void testRegisterCustomCommand() {
        registry.register("custom", () -> new ExitCommand());
        Command customCmd = registry.create("custom");
        assertNotNull(customCmd);
        assertTrue(customCmd instanceof ExitCommand);
    }
}
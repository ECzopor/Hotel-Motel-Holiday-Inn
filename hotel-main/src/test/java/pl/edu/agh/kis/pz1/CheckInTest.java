package pl.edu.agh.kis.pz1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class CheckInTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private final InputStream originalIn = System.in;

    @BeforeEach
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    public void restoreStreams() {
        System.setOut(originalOut);
        System.setIn(originalIn);
    }

    @Test
    public void testCheckInSuccessDefaultDate() {
        Hotel hotel = new Hotel(5, 1, 100);
        Room room = hotel.get_rooms().get(11);

        String simulatedInput = "11\nJan Kowalski\n0\n\n3\nBrak\n";
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        CheckInCommand command = new CheckInCommand(hotel);
        boolean result = command.execute();

        assertTrue(result);
        assertTrue(room.is_taken());
        assertTrue(outContent.toString().contains("Reserwacja wykonana pomyślnie"));
    }

    @Test
    public void testCheckInRoomRecoveryLoop() {
        Hotel hotel = new Hotel(5, 1, 100);
        Room room = hotel.get_rooms().get(11);

        String simulatedInput = "999\n11\nJan Kowalski\n0\n2026-10-15\n2\nTest\n";
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        CheckInCommand command = new CheckInCommand(hotel);
        boolean result = command.execute();

        assertTrue(result);
        assertTrue(room.is_taken());
        assertTrue(outContent.toString().contains("Musisz podać numer pokoju, który istnieje i jest wolny"));
    }

    @Test
    public void testCheckInGuestNameValidationLoop() {
        Hotel hotel = new Hotel(5, 1, 100);

        String simulatedInput = "11\nJan\nJan Kowalski\n0\n2026-10-15\n2\nTest\n";
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        CheckInCommand command = new CheckInCommand(hotel);
        command.execute();

        String output = outContent.toString();
        assertTrue(output.contains("Musisz podać imię oraz nazwisko"));
    }

    @Test
    public void testCheckInDateParsingErrorRecovery() {
        Hotel hotel = new Hotel(5, 1, 100);

        String simulatedInput = "11\nJan Kowalski\n0\nzla-data\n2026-10-15\n2\nTest\n";
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        CheckInCommand command = new CheckInCommand(hotel);
        command.execute();

        String output = outContent.toString();
        assertTrue(output.contains("Niepoprawny format daty"));
    }

    @Test
    public void testCheckInExceedsCapacityThrowsException() {
        Hotel hotel = new Hotel(5, 1, 100);

        String simulatedInput = "11\nJan Kowalski\n1\nAnna Nowak\n2026-10-15\n2\nTest\n";
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        CheckInCommand command = new CheckInCommand(hotel);

        Exception exception = assertThrows(IllegalArgumentException.class, command::execute);
        assertEquals("Wybrany pokój jest za mały.", exception.getMessage());
    }
}
package pl.edu.agh.kis.pz1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class ListTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    public void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    public void testListCommandWithFreeAndTakenRooms() {
        Hotel hotel = new Hotel(2, 1, 100);

        Room room101 = hotel.get_rooms().get(11);
        room101.reserve(new Guest("Jan", "Kowalski"), new ArrayList<>(), LocalDate.of(2026, 10, 15), 3, "Test");


        ListCommand command = new ListCommand(hotel);
        boolean result = command.execute();

        assertTrue(result, "ListCommand should return true to keep application loop running");

        String output = outContent.toString();

        assertTrue(output.contains("11 zajety"), "Pokój 101 powinien być oznaczony jako zajęty");
        assertTrue(output.contains("Jan Kowalski"), "Informacje o gościu powinny pojawić się przy liście");

        assertTrue(output.contains("12 wolny"), "Pokój 102 powinien być oznaczony jako wolny");
    }
}
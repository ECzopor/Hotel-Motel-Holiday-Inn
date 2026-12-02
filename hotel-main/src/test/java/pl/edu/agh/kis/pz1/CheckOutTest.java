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

public class CheckOutTest {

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
    public void testCheckOutSuccess() {
        Hotel hotel = new Hotel(5, 1, 100);
        Room room = hotel.get_rooms().get(11);
        LocalDate pastDate = LocalDate.now().minusDays(3); // 3 dni temu
        room.reserve(new Guest("Jan", "Kowalski"), new ArrayList<>(), pastDate, 5, "Test");

        assertTrue(room.is_taken());


        System.setIn(new ByteArrayInputStream("11\n".getBytes()));


        CheckOutCommand command = new CheckOutCommand(hotel);
        boolean result = command.execute();

        assertTrue(result, "Komenda powinna zwrócić true");
        assertFalse(room.is_taken(), "Pokój powinien zostać zwolniony");
        assertTrue(outContent.toString().contains("Należność za pobyt"), "Powinna wyświetlić się należność");
    }

    @Test
    public void testCheckOutNonExistingRoomThrowsException() {
        Hotel hotel = new Hotel(5, 1, 100);

        System.setIn(new ByteArrayInputStream("999\n".getBytes()));

        CheckOutCommand command = new CheckOutCommand(hotel);

        Exception exception = assertThrows(IllegalArgumentException.class, command::execute);
        assertEquals("Musisz podać numer pokoju, który istnieje", exception.getMessage());
    }

    @Test
    public void testCheckOutNotTakenRoomThrowsException() {
        Hotel hotel = new Hotel(5, 1, 100);
        Room room = hotel.get_rooms().get(11);
        assertFalse(room.is_taken());

        System.setIn(new ByteArrayInputStream("11\n".getBytes()));

        CheckOutCommand command = new CheckOutCommand(hotel);

        Exception exception = assertThrows(IllegalArgumentException.class, command::execute);
        assertEquals("Musisz podać numer pokoju, który jest zajęty", exception.getMessage());
    }
}
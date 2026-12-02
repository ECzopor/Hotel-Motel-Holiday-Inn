package pl.edu.agh.kis.pz1;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;

import static org.junit.jupiter.api.Assertions.*;

public class ViewTest {
    @Test
    public void testViewExistingRoom() {
        Hotel hotel = new Hotel(5, 1, 100);
        Room room = hotel.get_rooms().get(101);

        String simulatedInput = "11\n";
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        ViewCommand command = new ViewCommand(hotel);
        boolean result = command.execute();

        assertTrue(result, "Komenda powinna zwrócić true, aby utrzymać działanie aplikacji");
    }

    @Test
    public void testViewNonExistingRoomThrowsException() {
        Hotel hotel = new Hotel(5, 1, 100);

        String simulatedInput = "999\n";
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        ViewCommand command = new ViewCommand(hotel);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            command.execute();
        });

        assertEquals("Musisz podać numer pokoju, który istnieje", exception.getMessage());
    }
}

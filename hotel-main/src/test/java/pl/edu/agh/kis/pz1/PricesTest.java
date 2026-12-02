package pl.edu.agh.kis.pz1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class PricesTest {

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
    public void testPricesCommandOutputFormat() {
        Hotel hotel = new Hotel(2, 1, 150);

        PricesCommand command = new PricesCommand(hotel);
        boolean result = command.execute();

        assertTrue(result, "PricesCommand should return true to keep application running");


        String output = outContent.toString().trim();

        assertTrue(output.contains("11 150"));
        assertTrue(output.contains("12 150"));
    }

    @Test
    public void testPricesCommandEmptyHotel() {

        Hotel hotel = new Hotel(0, 0);

        PricesCommand command = new PricesCommand(hotel);
        command.execute();

        String output = outContent.toString().trim();
        assertTrue(output.isEmpty(), "Output should be empty for a hotel with no rooms");
    }
}
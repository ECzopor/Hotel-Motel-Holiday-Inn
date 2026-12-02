package pl.edu.agh.kis.pz1;

import com.opencsv.CSVReader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.FileReader;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class CsvReaderTest {

    @TempDir
    Path tempDir;

    private Path rightCsvFile;
    private Path wrongCsvFile;

    @BeforeEach
    public void setUp() throws Exception {
        rightCsvFile = tempDir.resolve("right.csv");
        String rightContent = "2,1\n" +
                "11,2,100,Standard,,,,\n" +
                "12,2,150,Deluxe,,,,\n";
        Files.writeString(rightCsvFile, rightContent);

       wrongCsvFile = tempDir.resolve("wrong.csv");
        String wrongContent = "1,2,3,4,5\n"; // Za dużo parametrów w nagłówku
        Files.writeString(wrongCsvFile, wrongContent);
    }

    @Test
    public void testReadRightCsvSuccess() {
        Hotel hotel = null;
        try (FileReader filereader = new FileReader(rightCsvFile.toFile());
             CSVReader csvreader = new CSVReader(filereader)) {

            String[] nextRecord = csvreader.readNext();
            assertNotNull(nextRecord);
            assertEquals(2, nextRecord.length);

            hotel = new Hotel(Integer.parseInt(nextRecord[0]), Integer.parseInt(nextRecord[1]));

            while ((nextRecord = csvreader.readNext()) != null) {
                hotel.insert_room(nextRecord);
            }
        } catch (Exception e) {
            fail("Odczyt poprawnego pliku nie powinien rzucić wyjątku: " + e.getMessage());
        }

        assertNotNull(hotel);
        assertEquals(2, hotel.get_rooms().size());
        assertTrue(hotel.get_rooms().contains(11));
        assertTrue(hotel.get_rooms().contains(12));
    }

    @Test
    public void testReadWrongCsvThrowsException() {
        Exception exception = assertThrows(Exception.class, () -> {
            try (FileReader filereader = new FileReader(wrongCsvFile.toFile());
                 CSVReader csvreader = new CSVReader(filereader)) {

                String[] nextRecord = csvreader.readNext();
                if (nextRecord == null) throw new IllegalArgumentException("Plik jest pusty.");
                if (nextRecord.length > 2) throw new IllegalArgumentException("Zły format");

                Hotel hotel = new Hotel(Integer.parseInt(nextRecord[0]), Integer.parseInt(nextRecord[1]));

                while ((nextRecord = csvreader.readNext()) != null) {
                    if (nextRecord.length > 9) throw new IllegalArgumentException("Zły format");
                    hotel.insert_room(nextRecord);
                }
            }
        });

        assertTrue(exception instanceof IllegalArgumentException, "Oczekiwano IllegalArgumentException");
        assertEquals("Zły format", exception.getMessage());
    }
}
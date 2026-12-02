package pl.edu.agh.kis.pz1;

import com.opencsv.CSVWriter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CsvWriterTest {

    @TempDir
    Path tempDir;

    @Test
    public void testHotelCsvSave() {
        Hotel hotel = new Hotel(2, 1, 100);

        LocalDate date = LocalDate.now();
        File file = tempDir.resolve("saved-hotel" + date + ".csv").toFile();

        try (FileWriter output = new FileWriter(file);
             CSVWriter writer = new CSVWriter(output)) {

            String[] header = hotel.get_info_for_csv();
            writer.writeNext(header);

            for (int k : hotel.get_rooms().keys()) {
                Room room = hotel.get_rooms().get(k);
                String[] data = room.get_info_for_csv();
                writer.writeNext(data);
            }
        } catch (Exception e) {
            fail("Zapis do pliku CSV nie powinien rzucić wyjątku: " + e.getMessage());
        }

        assertTrue(file.exists(), "Plik CSV powinien zostać utworzony");
        assertTrue(file.length() > 0, "Plik CSV nie powinien być pusty");

        try {
            List<String> lines = Files.readAllLines(file.toPath());
            assertTrue(lines.size() >= 2, "Plik powinien zawierać nagłówek oraz dane pokoi");

            assertEquals("\"2\",\"1\"", lines.get(0));

            assertTrue(lines.get(1).contains("11"));
        } catch (Exception e) {
            fail("Błąd podczas odczytu wygenerowanego pliku CSV w teście: " + e.getMessage());
        }
    }
}
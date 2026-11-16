package pl.edu.agh.kis.pz1;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Scanner;
import com.opencsv.CSVReader;

public class Main {
    public static void main(String[] args) {
        Hotel hotel;
        int numer_of_parms_in_csv = 9;
        if(args.length > 0)
        {
            try(FileReader filereader = new FileReader(args[0]); CSVReader csvreader = new CSVReader(filereader))
            {
                String[] nextRecord = csvreader.readNext();
                if(nextRecord == null)throw new IllegalArgumentException("Plik jest pusty.");
                if (nextRecord.length > 2) throw new IllegalArgumentException("Zły format");

                hotel = new Hotel(Integer.parseInt(nextRecord[0]), Integer.parseInt(nextRecord[1]));

                while((nextRecord = csvreader.readNext()) != null)
                {
                    if(nextRecord.length > numer_of_parms_in_csv)throw new IllegalArgumentException("Zły format");
                    hotel.insert_room(nextRecord);
                }
            }
            catch(FileNotFoundException e)
            {
                System.out.println("Brak pliku");
                return;
            }
            catch(Exception e)
            {
                System.out.println("Błąd podczas wczytywania danych");
                e.printStackTrace();
                return;
            }
        }
        else {
            hotel = new Hotel(50, 3, 90);
        }

        boolean endcode=true;
        CommandRegistry cr = new CommandRegistry();
        cr.legal_commands(hotel);
        Scanner scanner = new Scanner(System.in);
        while(scanner.hasNextLine() && endcode)
        {
            String line = scanner.nextLine().strip();
            if(line.isEmpty())continue;
            Command command = cr.create(line);
            endcode = command.execute();
        }
    }
}

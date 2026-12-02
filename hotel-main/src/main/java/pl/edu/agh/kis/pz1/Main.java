package pl.edu.agh.kis.pz1;

import java.io.File;import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.time.LocalDate;
import java.util.Scanner;
import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
/**
 * Entry point of the hotel management application.
 */
public class Main {
    /**
     * Starts the application: loads or creates the hotel and runs the command loop.
     * @param args - command line arguments (e.g. path to the CSV file)
     */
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
            while(endcode && scanner.hasNextLine())
            {
                String line = scanner.nextLine().strip();
                if(line.isEmpty())continue;
                try{
                    Command command = cr.create(line);
                    endcode = command.execute();
                } catch (Exception e)
                {
                    System.out.println("Błąd: " + e.getMessage());
                }
            }


        LocalDate date = LocalDate.now();
        String file_name = "saved-hotel" + date + ".csv";
        File file = new File(file_name);
        try(FileWriter output = new FileWriter(file);
            CSVWriter writer = new CSVWriter(output)){
            String[] header = hotel.get_info_for_csv();
            writer.writeNext(header);
            for(int k : hotel.get_rooms().keys())
            {
                Room room = hotel.get_rooms().get(k);
                String[] data = room.get_info_for_csv();
                writer.writeNext(data);
            }
            System.out.println("Dane sa zapisane");
        }
        catch(Exception e)
        {
            System.out.println("Błąd podczas zapisu danych");
            e.printStackTrace();
        }

        System.exit(0);
    }
}

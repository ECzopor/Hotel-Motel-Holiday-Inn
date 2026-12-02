
package pl.edu.agh.kis.pz1;

import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class StayTest {

    @Test
    public void test_get_guest_info_just_main(){
        Guest mainGuest = new Guest("Jan", "Kowalski");
        ArrayList<Guest> otherGuests = new ArrayList<>();
        LocalDate startDate = LocalDate.parse("2026-10-10");

        Stay stay = new Stay(mainGuest, otherGuests, startDate, 5, "abc");

        String expected = " main guest: Jan Kowalski others: -";
        assertEquals(expected, stay.get_guest_info());
    }

    @Test
    public void test_get_guest_info_all(){
        Guest mainGuest = new Guest("Jan", "Kowalski");
        ArrayList<Guest> otherGuests = new ArrayList<>();
        otherGuests.add(new Guest("Anna", "Kowalska"));
        otherGuests.add(new Guest("Piotr", "Nowak"));

        LocalDate startDate = LocalDate.parse("2026-10-10");
        Stay stay = new Stay(mainGuest, otherGuests, startDate, 5, "Brak uwag");

        String expected = " main guest: Jan Kowalski others: Anna Kowalska Piotr Nowak";
        assertEquals(expected, stay.get_guest_info());
    }

    // gałąź other_guests == null
    @Test
    public void test_get_guest_info_null_others(){
        Stay stay = new Stay(new Guest("Jan", "Kowalski"), null, LocalDate.parse("2026-10-10"), 5, "");
        assertEquals(" main guest: Jan Kowalski others: -", stay.get_guest_info());
    }

    // get_just_guest_and_date_info i get_full_info nie były wywoływane
    @Test
    public void test_list_and_view_formats(){
        Stay stay = new Stay(new Guest("Jan", "Kowalski"), null, LocalDate.parse("2026-10-10"), 3, "cicho");
        assertTrue(stay.get_just_guest_and_date_info().endsWith("starting date: 2026-10-10 end date: 2026-10-13"));
        assertTrue(stay.get_full_info().endsWith("starting date: 2026-10-10 number of days: 3 notes: cicho"));
    }

    // gałąź "ten sam dzień" -> 0
    @Test
    public void test_get_real_number_of_days_same_day(){
        Clock clock = Clock.fixed(Instant.parse("2026-10-15T12:00:00Z"), ZoneOffset.UTC);
        Stay stay = new Stay(new Guest("Jan", "Kowalski"), new ArrayList<>(), LocalDate.parse("2026-10-15"), 3, "");
        assertEquals(0, stay.get_real_number_of_days(clock));
    }

    // wersja bez parametru (zegar systemowy)
    @Test
    public void test_get_real_number_of_days_system_clock(){
        Stay stay = new Stay(new Guest("Jan", "Kowalski"), new ArrayList<>(), LocalDate.now().minusDays(4), 3, "");
        assertEquals(4, stay.get_real_number_of_days());
    }

    //CSV z null, z pustą listą i z kilkoma gośćmi (średnik)
    @Test
    public void test_get_info_for_csv_other_guest_variants(){
        Guest main = new Guest("Jan", "Kowalski");
        LocalDate d = LocalDate.parse("2026-10-10");
        assertEquals("", new Stay(main, null, d, 3, "").get_info_for_csv().get(1));
        assertEquals("", new Stay(main, new ArrayList<>(), d, 3, "").get_info_for_csv().get(1));

        ArrayList<Guest> two = new ArrayList<>(List.of(new Guest("Anna", "Nowak"), new Guest("Piotr", "Lis")));
        assertEquals("Anna Nowak;Piotr Lis", new Stay(main, two, d, 3, "").get_info_for_csv().get(1));
    }

    @Test
    public void test_equals_and_hashcode(){
        Guest main = new Guest("Jan", "Kowalski");
        LocalDate d = LocalDate.parse("2026-10-10");
        ArrayList<Guest> others = new ArrayList<>(List.of(new Guest("Anna", "Nowak")));

        Stay base = new Stay(main, others, d, 3, "n");
        Stay same = new Stay(new Guest("Jan", "Kowalski"), new ArrayList<>(others), d, 3, "n");
        assertEquals(base, same);
        assertEquals(base.hashCode(), same.hashCode());

        assertNotEquals(base, null);
        assertNotEquals(base, "stay");
        assertNotEquals(base, new Stay(main, others, d, 4, "n"));                  // dni
        assertNotEquals(base, new Stay(new Guest("X", "Y"), others, d, 3, "n"));   // główny gość
        assertNotEquals(base, new Stay(main, new ArrayList<>(), d, 3, "n"));       // inni goście
        assertNotEquals(base, new Stay(main, others, d.plusDays(1), 3, "n"));      // data
        assertNotEquals(base, new Stay(main, others, d, 3, "inna"));               // notatki
    }

    @Test
    public void test_get_real_number_of_days(){
        Clock clock = Clock.fixed(Instant.parse("2026-10-20T12:00:00Z"), ZoneOffset.UTC);
        LocalDate date = LocalDate.now(clock);
        Guest mainGuest = new Guest("Jan", "Kowalski");
        LocalDate startDate = LocalDate.parse("2026-10-15");

        Stay stay = new Stay(mainGuest, new ArrayList<>(), startDate, 10, "Test");

        assertEquals(5, stay.get_real_number_of_days(clock));
    }

    @Test
    public void test_get_real_number_of_days_future_throws_exception(){
        Clock clock = Clock.fixed(Instant.parse("2026-10-20T12:00:00Z"), ZoneOffset.UTC);
        Guest mainGuest = new Guest("Jan", "Kowalski");
        LocalDate startDate = LocalDate.parse("2026-10-25"); // Data w przyszłości względem 2026-10-20

        Stay stay = new Stay(mainGuest, new ArrayList<>(), startDate, 5, "Test");

        assertThrows(IllegalArgumentException.class, () -> {
            stay.get_real_number_of_days(clock);
        });
    }

    @Test
    public void test_get_info_for_csv(){
        Guest mainGuest = new Guest("Jan", "Kowalski");
        ArrayList<Guest> otherGuests = new ArrayList<>();
        otherGuests.add(new Guest("Anna", "Nowak"));

        LocalDate startDate = LocalDate.parse("2026-10-10");
        Stay stay = new Stay(mainGuest, otherGuests, startDate, 3, "Notatka testowa");

        ArrayList<String> csvData = stay.get_info_for_csv();

        assertEquals(5, csvData.size());
        assertEquals("Jan Kowalski", csvData.get(0));
        assertEquals("Anna Nowak", csvData.get(1)); // oddzieleni średnikiem
        assertEquals("2026-10-10", csvData.get(2));
        assertEquals("3", csvData.get(3));
        assertEquals("Notatka testowa", csvData.get(4));
    }

    @Test
    public void test_reserve_with_future_date_throws_exception() {
        Hotel hotel = new Hotel(5, 1, 100);
        Room room = hotel.get_rooms().get(11);

        Guest mainGuest = new Guest("Jan", "Kowalski");
        LocalDate futureDate = LocalDate.now().plusDays(5);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            room.reserve(mainGuest, new ArrayList<>(), futureDate, 3, "Test");
        });

        assertNotNull(exception.getMessage());
    }
}
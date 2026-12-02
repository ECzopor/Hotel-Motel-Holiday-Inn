
package pl.edu.agh.kis.pz1;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class RoomTest {

    @Test
    public void testConstructorsAndGetters() {
        Room room1 = new Room(101, 2, 100);
        assertEquals(101, room1.number);
        assertEquals(2, room1.max_capacity);
        assertEquals(100, room1.get_price_for_day());
        assertFalse(room1.is_taken());
        assertEquals("", room1.desc);

        Room room2 = new Room(102, 3, 200, "Apartament VIP");
        assertEquals(102, room2.number);
        assertEquals(3, room2.max_capacity);
        assertEquals(200, room2.get_price_for_day());
        assertFalse(room2.is_taken());
        assertEquals("Apartament VIP", room2.desc);
    }

    @Test
    public void testReserveSuccess() {
        Room room = new Room(201, 3, 150);
        Guest mainGuest = new Guest("Jan", "Kowalski");
        ArrayList<Guest> otherGuests = new ArrayList<>();
        otherGuests.add(new Guest("Anna", "Nowak"));

        LocalDate date = LocalDate.of(2026, 10, 15);
        boolean success = room.reserve(mainGuest, otherGuests, date, 5, "Brak uwag");

        assertTrue(success);
        assertTrue(room.is_taken());
    }

    @Test
    public void testReserveRoomTooSmallThrowsException() {
        Room room = new Room(202, 1, 100); // Max capacity = 1
        Guest mainGuest = new Guest("Jan", "Kowalski");

        ArrayList<Guest> otherGuests = new ArrayList<>();
        otherGuests.add(new Guest("Anna", "Nowak")); // Łącznie 2 osoby, a pojemność 1

        LocalDate date = LocalDate.of(2026, 10, 15);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            room.reserve(mainGuest, otherGuests, date, 3, "");
        });

        assertEquals("Wybrany pokój jest za mały.", exception.getMessage());
        assertFalse(room.is_taken());
    }

    @Test
    public void testReserveAlreadyTakenThrowsException() {
        Room room = new Room(203, 2, 100);
        Guest mainGuest1 = new Guest("Jan", "Kowalski");
        Guest mainGuest2 = new Guest("Piotr", "Nowak");
        LocalDate date = LocalDate.of(2026, 10, 15);

        room.reserve(mainGuest1, new ArrayList<>(), date, 3, "");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            room.reserve(mainGuest2, new ArrayList<>(), date, 3, "");
        });

        assertEquals("Wybrany pokój już jest zajęty", exception.getMessage());
    }

    @Test
    public void testFreeTheRoom() {
        Room room = new Room(204, 2, 120);
        room.reserve(new Guest("Jan", "Kowalski"), new ArrayList<>(), LocalDate.of(2026, 10, 15), 2, "");

        assertTrue(room.is_taken());

        room.free_the_room();
        assertFalse(room.is_taken());
        assertEquals(0, room.get_price_for_visit());
    }

    @Test
    public void testGetInfoForCsvEmptyRoom() {
        Room room = new Room(301, 2, 100, "Standard");
        String[] csvData = room.get_info_for_csv();

        assertEquals(9, csvData.length);
        assertEquals("301", csvData[0]);
        assertEquals("2", csvData[1]);
        assertEquals("100", csvData[2]);
        assertEquals("Standard", csvData[3]);
        assertEquals("", csvData[4]); // main guest
        assertEquals("", csvData[5]); // other guests
        assertEquals("", csvData[6]); // date
        assertEquals("", csvData[7]); // days
        assertEquals("", csvData[8]); // notes
    }

    @Test
    public void testGetInfoForCsvTakenRoom() {
        Room room = new Room(302, 2, 100, "Deluxe");
        LocalDate date = LocalDate.of(2026, 10, 10);
        room.reserve(new Guest("Jan", "Kowalski"), new ArrayList<>(), date, 4, "Test note");

        String[] csvData = room.get_info_for_csv();

        assertEquals(9, csvData.length);
        assertEquals("302", csvData[0]);
        assertEquals("2", csvData[1]);
        assertEquals("100", csvData[2]);
        assertEquals("Deluxe", csvData[3]);
        assertEquals("Jan Kowalski", csvData[4]);
        assertEquals("", csvData[5]); // brak innych gości to pusty string
        assertEquals("2026-10-10", csvData[6]);
        assertEquals("4", csvData[7]);
        assertEquals("Test note", csvData[8]);
    }


    @Test
    public void testPriceForVisitWhenTaken() {
        Room room = new Room(205, 2, 100);
        room.reserve(new Guest("Jan", "Kowalski"), new ArrayList<>(), LocalDate.now().minusDays(3), 5, "");
        assertEquals(300, room.get_price_for_visit());
    }

    @Test
    public void testGetFullInfoFreeRoom() {
        Room room = new Room(101, 2, 100, "opis");
        assertEquals("number: 101, desc: opis, price for one day: 100, max capacity: 2", room.get_full_info());
    }

    @Test
    public void testGetFullInfoTakenRoom() {
        Room room = new Room(101, 2, 100, "opis");
        room.reserve(new Guest("Jan", "Kowalski"), new ArrayList<>(), LocalDate.of(2026, 10, 10), 3, "notka");
        String info = room.get_full_info();
        assertTrue(info.contains("main guest: Jan Kowalski"));
        assertTrue(info.contains("notes: notka"));
    }

    @Test
    public void testGetListingInfoFree() {
        assertEquals("101 wolny", new Room(101, 2, 100).get_listing_info());
    }

    @Test
    public void testGetListingInfoTaken() {
        Room room = new Room(101, 2, 100);
        room.reserve(new Guest("Jan", "Kowalski"), new ArrayList<>(), LocalDate.of(2026, 10, 10), 3, "");
        assertTrue(room.get_listing_info().startsWith("101 zajety"));
    }

    @Test
    public void testEqualsAndHashCode() {
        Room a = new Room(101, 2, 100, "x");
        Room b = new Room(101, 2, 100, "x");
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, null);
        assertNotEquals(a, "101");
    }

    @Test
    public void testNotEqualsEachFieldDiffers() {
        Room base = new Room(101, 2, 100, "x");
        assertNotEquals(base, new Room(102, 2, 100, "x"));  // number
        assertNotEquals(base, new Room(101, 2, 999, "x"));  // price
        assertNotEquals(base, new Room(101, 3, 100, "x"));  // capacity
        assertNotEquals(base, new Room(101, 2, 100, "y"));  // desc

        Room withHotel = new Room(101, 2, 100, "x");
        withHotel.hotel = new Hotel(1, 1);
        assertNotEquals(base, withHotel);                   // hotel

        Room withStay = new Room(101, 2, 100, "x");
        withStay.reserve(new Guest("Jan", "K"), new ArrayList<>(), LocalDate.of(2026, 10, 10), 1, "");
        assertNotEquals(base, withStay);                    // stay
    }
}
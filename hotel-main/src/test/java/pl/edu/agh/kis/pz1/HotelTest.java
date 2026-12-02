package pl.edu.agh.kis.pz1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HotelTest {

    /**
     * Tests the default constructor with base pricing and room generation structure.
     */
    @Test
    public void testDefaultConstructor() {
        Hotel hotel = new Hotel(5, 2, 100);

        assertEquals(10, hotel.get_rooms().keys().size());

        String[] csvInfo = hotel.get_info_for_csv();
        assertEquals(2, csvInfo.length);
        assertEquals("5", csvInfo[0]);
        assertEquals("2", csvInfo[1]);
    }

    /**
     * Tests inserting an empty room using CSV data array format.
     */
    @Test
    public void testInsertEmptyRoom() {
        Hotel hotel = new Hotel(10, 2);

        String[] roomData = {"101", "2", "150", "Pokój standardowy", "", "", "", "", ""};

        hotel.insert_room(roomData);

        assertTrue(hotel.get_rooms().contains(101));
        Room room = hotel.get_rooms().get(101);
        assertNotNull(room);
        assertFalse(room.is_taken());
        assertEquals(150, room.get_price_for_day());
    }

    /**
     * Tests inserting a room that has an active stay/reservation with main and other guests.
     */
    @Test
    public void testInsertRoomWithActiveStay() {
        Hotel hotel = new Hotel(10, 2);

        String[] roomData = {
                "102",
                "3",
                "200",
                "Apartament",
                "Jan Kowalski",
                "Anna Nowak; Piotr Wiśniewski",
                "2026-10-15",
                "5",
                "VIP guest"
        };

        hotel.insert_room(roomData);

        assertTrue(hotel.get_rooms().contains(102));
        Room room = hotel.get_rooms().get(102);
        assertTrue(room.is_taken());
    }

    /**
     * Tests equals and hashCode contract for Hotel objects.
     */
    @Test
    public void testEqualsAndHashCode() {
        Hotel hotel1 = new Hotel(5, 1, 100);
        Hotel hotel2 = new Hotel(5, 1, 100);
        Hotel hotel3 = new Hotel(3, 2, 100);

        assertEquals(hotel1, hotel2);
        assertEquals(hotel1.hashCode(), hotel2.hashCode());
        assertNotEquals(hotel1, hotel3);
        assertNotEquals(hotel1, null);
    }
}
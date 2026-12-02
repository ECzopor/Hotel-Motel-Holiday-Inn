package pl.edu.agh.kis.pz1;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class GuestTest {
    @Test
    public void test_get_info() {
        Guest g1 = new Guest("ala", "kot");
        assertEquals("ala kot", g1.get_info());
    }

    @Test
    public void test_equals_and_hashcode() {
        Guest g1 = new Guest("Jan", "Kowalski");
        Guest g2 = new Guest("Jan", "Kowalski");
        Guest g3 = new Guest("Piotr", "Nowak");

        assertEquals(g1, g2);
        assertNotEquals(g1, g3);
        assertNotEquals(g1, null);
        assertNotEquals(g1, "Jan Kowalski");

        assertEquals(g1.hashCode(), g2.hashCode());
    }

}

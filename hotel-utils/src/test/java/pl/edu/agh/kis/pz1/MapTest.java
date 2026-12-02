package pl.edu.agh.kis.pz1;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MapTest {
    @Test
    public void add_one_pair_str_int(){
        String key = new String("hello");
        int x = 12;
        MyMap<String, Integer>mp = new MyMap<>();
        mp.put(key, x);
        assertTrue(mp.contains("hello"));
        assertEquals(1, mp.size());
    }

    @Test
    public void add_one_pair_int_str(){
        String key = new String("hello");
        int x = 12;
        MyMap<Integer, String>mp = new MyMap<>();
        mp.put(x, key);
        assertTrue(mp.contains(12));
        assertEquals(1, mp.size());
    }

    //Niezależność listy keys()
    @Test
    public void test_key_list_independence(){
        MyMap<String, Integer>mp = new MyMap<>();
        mp.put("key", 1);
        List<String> keys = mp.keys();
        keys.clear();
        assertTrue(mp.contains("key"));
    }

    @Test
    public void test_keys_snapshot_independence() {
        MyMap<String, Integer> mp = new MyMap<>();
        mp.put("a", 1);

        List<String> keysSnapshot = mp.keys();
        assertEquals(1, keysSnapshot.size());

        mp.put("b", 2);

        assertEquals(1, keysSnapshot.size(), "Wcześniej pobrana lista kluczy nie powinna uwzględniać późniejszych zmian w mapie");
        assertFalse(keysSnapshot.contains("b"));
    }

    @Test
    public void test_null_as_key()
    {
        MyMap<String, Integer>mp = new MyMap<>();
        assertThrows(IllegalArgumentException.class, () -> mp.put(null, 1));
        assertThrows(IllegalArgumentException.class, () -> mp.put("test", null));
        assertThrows(IllegalArgumentException.class, () -> mp.get(null));
        assertThrows(IllegalArgumentException.class, () -> mp.remove(null));
    }


    @Test
    public void test_update_existing_key() {
        MyMap<String, String> mp = new MyMap<>();
        mp.put("status", "wolny");
        mp.put("status", "zajęty");

        assertEquals(1, mp.size(), "Rozmiar mapy nie powinien wzrosnąć przy nadpisywaniu klucza");
        assertEquals("zajęty", mp.get("status"), "Wartość powinna zostać zaktualizowana");
    }

    @Test
    public void test_remove_element() {
        MyMap<Integer, String> mp = new MyMap<>();
        mp.put(101, "Pokój 1");
        mp.put(102, "Pokój 2");

        assertTrue(mp.remove(101));
        assertFalse(mp.contains(101));
        assertNull(mp.get(101));
        assertEquals(1, mp.size());

        // Próba usunięcia nieistniejącego klucza
        assertFalse(mp.remove(999));
    }

    @Test
    public void test_empty_map_behavior() {
        MyMap<String, Integer> mp = new MyMap<>();
        assertEquals(0, mp.size());
        assertNull(mp.get("non-existent"));
        assertFalse(mp.contains("non-existent"));
        assertFalse(mp.remove("non-existent"));
        assertTrue(mp.keys().isEmpty());
    }

    @Test
    public void test_equals()
    {
        String key1 = new String("key");
        String key2 = new String("key");
        MyMap<String, Integer>mp = new MyMap<>();
        mp.put(key1, 1);
        MyMap<String, Integer>mp1 = new MyMap<>();
        mp1.put(key2 , 1);

        assertTrue(mp.equals(mp1));
        assertEquals(mp.hashCode(), mp1.hashCode());

    }


    @Test
    public void test_equals_edge_cases() {
        MyMap<String, Integer> mp1 = new MyMap<>();
        MyMap<String, Integer> mp2 = new MyMap<>();

        assertEquals(mp1, mp2);
        assertEquals(mp1.hashCode(), mp2.hashCode());

        mp1.put("a", 1);
        assertNotEquals(mp1, mp2);
    }

    @Test
    public void test_remove_from_middle_of_three() {
        MyMap<String, String> mp = new MyMap<>();
        mp.put("first", "val1");
        mp.put("middle", "val2");
        mp.put("third", "val3");

        assertTrue(mp.remove("middle"));

        assertEquals(2, mp.size());
        assertFalse(mp.contains("middle"));
        assertNull(mp.get("middle"));

        assertEquals("val1", mp.get("first"));
        assertEquals("val3", mp.get("third"));
    }

}

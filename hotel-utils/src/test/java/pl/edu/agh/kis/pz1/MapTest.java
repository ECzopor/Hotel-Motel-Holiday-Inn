package pl.edu.agh.kis.pz1;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MapTest {
//    @Test
//    public void test_put_same_keys()
//    {
//        MyMap<String, Integer>mp = new MyMap<>();
//        mp.put("key", 1);
//        int size = mp.size();
//        mp.put("key", 1);
//        assertEquals(size, mp.size());
//    }
    //Niezależność listy keys()
    @Test
    public void test_key_list_independence(){
        MyMap<String, Integer>mp = new MyMap<>();
        mp.put("key", 1);
        List<String> keys = mp.keys();
        keys.clear();
        assertTrue(mp.contains("key"));
    }

    //null jako klucz
    @Test
    public void test_null_as_key()
    {
        MyMap<String, Integer>mp = new MyMap<>();
        assertThrows(IllegalArgumentException.class, () -> mp.put(null, 1));
        assertThrows(IllegalArgumentException.class, () -> mp.put("test", null));
        assertThrows(IllegalArgumentException.class, () -> mp.get(null));
        assertThrows(IllegalArgumentException.class, () -> mp.remove(null));
    }


}

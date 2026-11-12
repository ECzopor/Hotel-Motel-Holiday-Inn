package pl.edu.agh.kis.pz1;
import java.util.List;

public interface Map<K, V> {
    boolean put(K key, V value);
    V get(K key);
    java.util.List<K> keys();
    boolean remove(K key);
    boolean contains(K key);
}

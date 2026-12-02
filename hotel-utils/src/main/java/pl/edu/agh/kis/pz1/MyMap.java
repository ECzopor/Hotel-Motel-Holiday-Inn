package pl.edu.agh.kis.pz1;
import java.util.ArrayList;
import  java.util.List;
import java.util.Objects;

/***
 * MyMap wykorzystuje dwie listy, jedną dla kluczy i drugą dla wartośc
 * @param <K> -type of key values
 * @param <V> - type of elements
 */
public class MyMap<K,V> implements Map<K, V>{
    private List<K> keys_ls;
    private List<V> vals_ls;

    public MyMap()
    {
        keys_ls = new ArrayList<>();
        vals_ls= new ArrayList<>();
    }

    /***
     * Dodaje parę lub zastępuje wartość istniejącego klucza. W obu przypadkach zwraca true; brak
     * duplikatu klucza.
     * @param key
     * @param value
     * @return
     */
    @Override
    public boolean put(K key, V value)
    {
        if(key == null || value == null) throw new IllegalArgumentException("Key or value can't be a null.");

        int id = keys_ls.indexOf(key);
        if(id != -1) vals_ls.set(id, value);
        else {
            keys_ls.add(key);
            vals_ls.add(value);
        }
        return true;
    }

    /***
     * get zwraca wartość albo null dla brakującego klucza
     * @param key
     * @return
     */
    @Override
    public V get(K key)
    {
        if(key == null) throw new IllegalArgumentException("Key can't be a null.");

        int id = keys_ls.indexOf(key);
        if(id != -1) return vals_ls.get(id);
        else  return null;
    }

    /***
     * Niezależna lista, każdy klucz raz; modyfikacja listy wynikowej nie modyfikuje mapy. Kolejność
     * dowolna.
     * @return
     */
    @Override
    public java.util.List<K> keys()
    {
        return new ArrayList<>(keys_ls);
    }

    /***
     * Usuwa obie części pary. true po usunięciu; false, gdy klucza nie było.
     * @param key
     * @return
     */
    @Override
    public boolean remove(K key)
    {
        if(key == null) throw new IllegalArgumentException("Key can't be a null."); //should i return false here?

        int id = keys_ls.indexOf(key);
        if(id != -1)
        {
            vals_ls.remove(id);
            keys_ls.remove(id);
            return true;
        }
        else return false;
    }

    /***
     * contains informuje o jego obecności.
     * @return
     */
    @Override
    public boolean contains(K key){
        return keys_ls.contains(key);
    }

    @Override
    public boolean equals(Object o)
    {
        if(o == null)return false;
        if(!(o instanceof MyMap<?,?> other))return false;
        return keys_ls.equals(other.keys_ls) && vals_ls.equals(other.vals_ls);
    }

    @Override
    public int hashCode() {
        return Objects.hash(keys_ls, vals_ls);
    }

    public int size()
    {
        return keys_ls.size();
    }

}

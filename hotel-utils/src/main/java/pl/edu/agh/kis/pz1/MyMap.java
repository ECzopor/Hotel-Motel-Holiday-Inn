package pl.edu.agh.kis.pz1;
import java.util.ArrayList;
import  java.util.List;
import java.util.Objects;

public class MyMap<K,V> implements Map<K, V>{
    private List<K> keys_ls;
    private List<V> vals_ls;

    public MyMap()
    {
        keys_ls = new ArrayList<>();
        vals_ls= new ArrayList<>();
    }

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

    @Override
    public V get(K key)
    {
        if(key == null) throw new IllegalArgumentException("Key can't be a null.");

        int id = keys_ls.indexOf(key);
        if(id != -1) return vals_ls.get(id);
        else  return null;
    }

    @Override
    public java.util.List<K> keys()
    {
        return new ArrayList<>(keys_ls);
    }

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

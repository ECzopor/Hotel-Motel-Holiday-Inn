
package pl.edu.agh.kis.pz1;

import java.util.Objects;

/**
 * A hotel guest described by name and surname.
 */
public class Guest {
    String name;
    String surname;

    /***
     * Constructor for guests
     * @param n - name
     * @param s -surname
     */
    Guest(String n, String s)
    {
        name = n;
        surname = s;
    }

    /***
     * Getter for info in correct format
     * @return name adn surname separeted by space
     */
    public String get_info()
    {
        String str = name+" "+surname;
        return str.trim();
    }

    /**
     * Compares guests by name and surname.
     * @param o - object to compare with
     * @return {@code true} if both guests have the same name and surname
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Guest guest = (Guest) o;
        return Objects.equals(name, guest.name) && Objects.equals(surname, guest.surname);
    }

    /**
     * Hash code consistent with {@link #equals(Object)}.
     * @return hash code of the guest
     */
    @Override
    public int hashCode() {
        return Objects.hash(name, surname);
    }
}
 
# Hotel Reservation System (Java Maven Multi-Module Project)

A robust multi-module Java application for managing hotel rooms, check-ins, check-outs, prices, and persistent storage via CSV files, built using Test-Driven Development (TDD) principles.


1.RUNNING THE CODE

To build the project along with all dependencies into a single executable JAR file, navigate to the root directory of the project and run:

```bash
mvn clean package
```

You can then run the application using this command:
```bash
java -jar hotel-main/target/hotel.jar
```
Note: The output JAR file name was shortened from the default ```hotel-main-1.0-SNAPSHOT-jar-with-dependencies.jar``` to a simpler ```hotel.jar``` ia the ```maven-assembly-plugin``` configuration inside``` hotel-main/pom.xml```.

If you want to run it on the csv file simply pass it like so:

```bash
java -jar hotel-main/target/hotel.jar exaple.csv
```

2.FORMAT FOR THE CVS

General Rules:

    First line: Defines total number of rooms and number of floors (rooms, floors).

    Subsequent lines: Room and stay details following this schema:room_id, max_capacity, price_for_one_day, desc, main_guest, other_guests, starting_date, numer_of_days, notes

An expalae is provieded in file exaple.csv:
```csv
5,3
11,2,150,Standardowy pokój dwuosobowy,Jan Kowalski,Anna Kowalska,2026-11-10,5,Blisko windy
12,2,220,Pokój dwuosobowy Deluxe,,,,,
13,2,160,Standardowy pokój z dwoma łóżkami pojedynczymi,Piotr Nowak,,2026-01-10,3,Widok na cichą ulicę
14,4,350,Apartament rodzinny,Katarzyna Wiśniewska,Tomasz Wiśniewski;Zofia Wiśniewska,2026-11-02,10,Prośba o dodatkowe koce
```
Rules:
- for the csv to be correct all the name of guetss need to be put in correct foramt that is NAME + SPACE + SURNAME
- Date needs to be in correct format that is YYYY-MM-DD
- if the room is free (stay = null) then put all the info about the stay to and epmty string "" so it will be like so: ```12,2,220,Pokój dwuosobowy Deluxe,,,,,```

3. Module Structure

The project is structured as a Maven multi-module architecture:

    hotel (Parent Module): Manages shared configurations, plugin versions (Surefire, JaCoCo, Sonar) and dependencies (JUnit 5), and reactor build order.

    hotel-utils (Shared Library Module): Contains core domain logic, custom data structures (MyMap)

    hotel-main (Application Module): Contains the main entry point (Main), command pattern infrastructure (CommandRegistry, commands like CheckInCommand, PricesCommand, etc.), model classes (Room, Guest, Stay), and file I/O operations via OpenCSV.

4. Custom MyMap Implementation

To fulfill course requirements without relying on java.util.Map for core custom structure logic, a custom generic collection MyMap<K, V> was implemented using parallel lists (ArrayList internally):

    Strict Null Safety: Throws IllegalArgumentException immediately if any method (put, get, remove, contains) receives a null key, or if put receives a null value. The state remains completely unchanged upon throwing an exception (no partial changes).

    Immutability of Keys Snapshot: The keys() method returns an independent snapshot list of keys. Subsequent modifications to the map do not affect the returned list, and modifying the returned list does not affect the internal map state.

    equals and hashCode: Correctly implemented to compare entries regardless of insertion order, correctly handling distinct object instances that are equal according to .equals() (e.g., independently instantiated String keys).

    Invariants: Key and value lists maintain equal length and strict positional mapping at all times, verified extensively for middle-element removals and updates.

5. Scope of Commands & Extensions

The interactive command-line interface supports the following commands, handled dynamically via CommandRegistry:

    prices: Displays daily rental prices for all available rooms.

    view: Shows detailed information about specific rooms or active stays.

    checkin: Interactively registers a guest stay for a selected room, validating guest name formats, guest limits vs. room capacity, and stay duration.

    checkout / list: Calculates stay costs based on real elapsed days and frees up rooms.

    exit: Safely terminates the application and triggers an automatic state backup to a timestamped CSV file (saved-hotel<date>.csv).

6. Source of Current Date (Clock)

    Time-dependent operations and stay cost calculations utilize java.time.Clock injected or referenced cleanly across date-checking methods.

    This design allows deterministic unit testing using fixed clocks (Clock.fixed(...)), avoiding flaky tests dependent on real-world system time.

    Future check-in dates and negative stay durations are strictly disallowed and caught during validation.

7. Test Mapping (H-T1 – H-T8)

The test suite thoroughly covers functional units in accordance with course verification standards:

    H-T1 (Core Model & Room Tests): RoomTest (verifies constructors, capacity constraints, room reservation flows, CSV row serialization, and state rollback on failure).

    H-T2 (Custom Map Basic Operations): MapTest (add_one_pair_str_int, add_one_pair_int_str, empty map handling, and basic size/contains checks).

    H-T3 (Map Equality & Null Safety): MapTest (test_equals, test_null_as_key, ensuring zero partial modifications on exceptions).

    H-T4 (Map Invariants & Removals): MapTest (test_remove_from_middle_of_three, maintaining parallel list integrity).

    H-T5 (Map Key Snapshot Independence): MapTest (test_key_list_independence, test_keys_snapshot_independence).

    H-T6 (CSV Loading & Validation): MainTest & Hotel validation tests (verifying transactional rollback on corrupt data, duplicate room IDs, and correct parsing via OpenCSV).

    H-T7 (Date & Stay Logic): StayTest (verifying Clock-based date calculations, handling zero-day or positive stays, and rejecting future check-ins).

    H-T8 (Commands & CLI Execution): CommandRegistryTest & MainTest (verifying command lookup, normalisation, input loops, and graceful application exit/backup).

8. Code Coverage & Exclusions

    JaCoCo Plugin Integration: Configured to run during the verify phase to monitor test coverage across modules.

    Exclusions Scope & Rationale:

        Standard boilerplate getters, setters, generated hashCode/equals method signatures in basic data carriers (where logical execution is fully exercised or trivial) are excluded where appropriate to keep metric quality high.

        System entry points (Main.main orchestration loops interacting directly with standard IO streams and process exit calls) have specific execution lines isolated where interacting directly with JVM shutdown (System.exit), ensuring core business logic maintains a high, uncompromised test coverage threshold.
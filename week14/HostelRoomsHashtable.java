import java.util.*;

public class HostelRoomsHashtable {
    public static void main(String[] args) {
        Hashtable<Integer, String> rooms = new Hashtable<>();
        rooms.put(101, "Asha");
        rooms.put(102, "Ravi");
        allocate(rooms, 103, "Meena");
        allocate(rooms, 102, "Divya");
        System.out.println(rooms.remove(101) + " vacated room 101");
        System.out.println("Rooms: " + rooms);
        try { rooms.put(104, null); }
        catch (NullPointerException e) {
            System.out.println("Hashtable does not allow null");
        }
    }
    static void allocate(Hashtable<Integer, String> r, int room, String n) {
        String old = r.putIfAbsent(room, n);
        System.out.println(old == null ? "Room " + room + " -> " + n
                : "Room " + room + " taken by " + old);
    }
}

package Hashing;
import java.util.*;


public class Hashmap {
    public static void main(String[] args) {

        // Declaring the Hashmaps in java.
        HashMap<String, Integer> map = new HashMap<>();

        // Adding an item to Hashmaps.
        map.put("Parth", 89);
        map.put("Ambar", 83);
        map.put("Jagpal", 92);
        map.put("Rohit", 80);
        map.put("Kunal", 90);

        // Accessing any value from the Hashmaps.
        System.out.println(map.get("Jagpal"));

        // To check whether any key or value presents in the Hashmap or not.
        System.out.println(map.containsKey("Parth"));
        System.out.println(map.containsKey("Piyush"));
        System.out.println(map.containsValue(89));
        System.out.println(map.containsValue(99));


        // Loop through the Hashmap.
        for (String i : map.keySet()) {
            System.out.println(map.get(i));
        }

        Set<String> keys = map.keySet();
        for (String i : keys) {
            System.out.println(map.get(i));
        }

        // Getting the keys and values together.
        Set<Map.Entry<String, Integer>> entries = map.entrySet();
        for (Map.Entry<String, Integer> entry : entries) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }


        // Remove any item from the Hashmaps.
        map.remove("Parth");
        System.out.println(map.get("Parth"));


    }
}

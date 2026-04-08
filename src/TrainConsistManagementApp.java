import java.util.*;
class Bogie {
    String name;
    int capacity;
    Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }
    @Override
    public String toString() {
        return name + " (" + capacity + ")";
    }
}
public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");
        System.out.println("\n--- Sorting Bogies by Capacity ---");
        List<Bogie> bogieList = new ArrayList<>();
        bogieList.add(new Bogie("Sleeper", 72));
        bogieList.add(new Bogie("AC Chair", 60));
        bogieList.add(new Bogie("First Class", 40));
        bogieList.sort(Comparator.comparingInt(b -> b.capacity));
        for (Bogie b : bogieList) {
            System.out.println(b);
        }
    }
}

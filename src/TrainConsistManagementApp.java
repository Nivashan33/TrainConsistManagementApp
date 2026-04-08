import java.util.*;
import java.util.stream.Collectors;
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
        List<Bogie> bogieList = new ArrayList<>();
        bogieList.add(new Bogie("Sleeper", 72));
        bogieList.add(new Bogie("AC Chair", 60));
        bogieList.add(new Bogie("First Class", 40));
        System.out.println("\n--- Filtering Bogies with Capacity > 60 ---");
        List<Bogie> filteredBogies = bogieList.stream()
                .filter(b -> b.capacity > 60)
                .collect(Collectors.toList());
        for (Bogie b : filteredBogies) {
            System.out.println(b);
        }
    }
}

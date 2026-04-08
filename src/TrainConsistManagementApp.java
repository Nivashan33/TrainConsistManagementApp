import java.util.*;
import java.util.stream.Collectors;
class Bogie {
    String name;
    int capacity;
    String type;
    Bogie(String name, int capacity, String type) {
        this.name = name;
        this.capacity = capacity;
        this.type = type;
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
        bogieList.add(new Bogie("Sleeper", 72, "Passenger"));
        bogieList.add(new Bogie("AC Chair", 60, "Passenger"));
        bogieList.add(new Bogie("First Class", 40, "Passenger"));
        bogieList.add(new Bogie("Cargo", 100, "Goods"));
        bogieList.add(new Bogie("Parcel", 80, "Goods"));
        System.out.println("\n--- Grouping Bogies by Type ---");
        Map<String, List<Bogie>> groupedBogies =
                bogieList.stream()
                        .collect(Collectors.groupingBy(b -> b.type));
        for (String type : groupedBogies.keySet()) {
            System.out.println(type + " Bogies: " + groupedBogies.get(type));
        }
    }
}

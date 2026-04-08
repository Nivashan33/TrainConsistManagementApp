import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;
import java.util.Set;
public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");
        List<String> trainConsist = new ArrayList<>();
        System.out.println("Train consist initialized.");
        System.out.println("Initial bogie count: " + trainConsist.size());
        System.out.println("\n--- Adding Passenger Bogies ---");
        trainConsist.add("Sleeper");
        trainConsist.add("AC Chair");
        trainConsist.add("First Class");
        System.out.println("Bogies after addition: " + trainConsist);
        System.out.println("\n--- Removing a Bogie (AC Chair) ---");
        trainConsist.remove("AC Chair");
        System.out.println("\n--- Checking Bogie Existence ---");
        if (trainConsist.contains("Sleeper")) {
            System.out.println("Sleeper bogie exists in the train.");
        }
        System.out.println("\nFinal Train Consist: " + trainConsist);
        System.out.println("\n--- Tracking Unique Bogie IDs ---");
        Set<Integer> bogieIDs = new HashSet<>();
        bogieIDs.add(101);
        bogieIDs.add(102);
        bogieIDs.add(103);
        bogieIDs.add(102);
        bogieIDs.add(101);
        System.out.println("Unique Bogie IDs: " + bogieIDs);
    }
}

import java.util.Arrays;
public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");
        String[] bogieNames = {"Sleeper", "AC Chair", "First Class", "Cargo", "Guard"};
        System.out.println("\n--- Before Sorting ---");
        System.out.println(Arrays.toString(bogieNames));
        Arrays.sort(bogieNames);
        System.out.println("\n--- After Sorting (Alphabetical Order) ---");
        System.out.println(Arrays.toString(bogieNames));
    }
}

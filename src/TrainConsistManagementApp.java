import java.util.Scanner;
public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");
        String[] bogieIDs = {"B101", "B205", "B309", "B450", "B512"};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Bogie ID to search: ");
        String key = sc.nextLine();
        boolean found = false;
        for (String id : bogieIDs) {
            if (id.equals(key)) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("Bogie ID found!");
        } else {
            System.out.println("Bogie ID not found.");
        }
        sc.close();
    }
}

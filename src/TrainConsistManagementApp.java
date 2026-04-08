import java.util.Arrays;
import java.util.Scanner;
public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");
        String[] bogieIDs = {"B101", "B205", "B309", "B450", "B512"};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Bogie ID to search: ");
        String key = sc.nextLine();
        int low = 0;
        int high = bogieIDs.length - 1;
        boolean found = false;
        while (low <= high) {
            int mid = (low + high) / 2;
            int result = key.compareTo(bogieIDs[mid]);
            if (result == 0) {
                found = true;
                break;
            } else if (result > 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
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
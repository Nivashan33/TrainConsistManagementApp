import java.util.*;
class GoodsBogie {
    String type;
    String cargo;
    GoodsBogie(String type, String cargo) {
        this.type = type;
        this.cargo = cargo;
    }
}
public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");
        List<GoodsBogie> goodsList = new ArrayList<>();
        goodsList.add(new GoodsBogie("Cylindrical", "Petroleum"));
        goodsList.add(new GoodsBogie("Box", "Coal"));
        goodsList.add(new GoodsBogie("Flatbed", "Steel"));
        System.out.println("\n--- Safety Compliance Check ---");
        boolean isSafe = goodsList.stream()
                .allMatch(b ->
                        (!b.type.equals("Cylindrical") || b.cargo.equals("Petroleum"))
                );
        if (isSafe) {
            System.out.println("Train is SAFE and compliant.");
        } else {
            System.out.println("Train is NOT SAFE.");
        }
    }
}

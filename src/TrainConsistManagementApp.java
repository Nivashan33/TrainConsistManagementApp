import java.util.*;
import java.util.stream.Collectors;
class Bogie {
    String name;
    int capacity;
    Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }
}
public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");
        List<Bogie> bogieList = new ArrayList<>();
        for (int i = 0; i < 10000; i++) {
            bogieList.add(new Bogie("Bogie" + i, i % 100));
        }
        long startLoop = System.nanoTime();
        List<Bogie> loopResult = new ArrayList<>();
        for (Bogie b : bogieList) {
            if (b.capacity > 50) {
                loopResult.add(b);
            }
        }
        long endLoop = System.nanoTime();
        long loopTime = endLoop - startLoop;
        long startStream = System.nanoTime();
        List<Bogie> streamResult = bogieList.stream()
                .filter(b -> b.capacity > 50)
                .collect(Collectors.toList());
        long endStream = System.nanoTime();
        long streamTime = endStream - startStream;
        System.out.println("\n--- Performance Comparison ---");
        System.out.println("Loop Time (ns): " + loopTime);
        System.out.println("Stream Time (ns): " + streamTime);
    }
}

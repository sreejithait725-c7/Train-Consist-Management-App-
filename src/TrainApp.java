import java.util.Arrays;
import java.util.List;
public class TrainApp
{
    public static void main(String[] args)
    {
        List<Bogie> bogies = Arrays.asList(
                new Bogie("Sleeper", 50),
                new Bogie("AC Chair", 80),
                new Bogie("First Class", 100),
                new Bogie("Sleeper", 60),
                new Bogie("AC Chair", 70)
        );
        int totalSeats = bogies.stream()
                .map(b -> b.capacity)
                .reduce(0, Integer::sum);
        System.out.println("Total Seating Capacity of Train: " + totalSeats);
        System.out.println("\nOriginal Bogie List (unchanged):");
        bogies.forEach(System.out::println);
    }
}
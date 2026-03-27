import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
public class TrainConsist
{
    public static void main(String[] args)
    {
        List<PassengerBogie> bogies = Arrays.asList(
                new PassengerBogie("Sleeper", 50),
                new PassengerBogie("AC Chair", 80),
                new PassengerBogie("First Class", 100),
                new PassengerBogie("Sleeper", 60),
                new PassengerBogie("AC Chair", 70)
        );
        List<PassengerBogie> filteredBogies = bogies.stream()
                .filter(b -> b.capacity > 60)
                .collect(Collectors.toList());
        System.out.println("Filtered Passenger Bogies (capacity > 60):");
        filteredBogies.forEach(System.out::println);
        System.out.println("\nOriginal Bogie List (unchanged):");
        bogies.forEach(System.out::println);
    }
}
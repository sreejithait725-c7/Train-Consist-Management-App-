import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TrainManagement
{
    public static void main(String[] args)
    {
        List<Bogie> bogies = Arrays.asList(
                new Bogie("Sleeper", 50),
                new Bogie("AC Chair", 80),
                new Bogie("First Class", 100),
                new Bogie("Sleeper", 60),
                new Bogie("AC Chair", 70),
                new Bogie("Goods Rectangular", 200),
                new Bogie("Goods Cylindrical", 150)
        );
        Map<String, List<Bogie>> groupedBogies = bogies.stream()
                .collect(Collectors.groupingBy(b -> b.type));
        System.out.println("Grouped Bogies by Type:");
        groupedBogies.forEach((type, list) -> {
            System.out.println(type + ":");
            list.forEach(System.out::println);
        });
        System.out.println("\nOriginal Bogie List (unchanged):");
        bogies.forEach(System.out::println);
    }
}
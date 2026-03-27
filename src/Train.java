import java.util.Arrays;
import java.util.List;
public class Train
{
    public static void main(String[] args)
    {
        List<UC12> goodsBogies = Arrays.asList(
                new UC12("Rectangular", "Coal"),
                new UC12("Cylindrical", "Petroleum"),
                new UC12("Box", "Grain"),
                new UC12("Cylindrical", "Petroleum")
        );
        boolean isSafe = goodsBogies.stream()
                .allMatch(b -> !(b.type.equals("Cylindrical") && !b.cargo.equals("Petroleum")));
        System.out.println("Safety Compliance Check:");
        if (isSafe)
        {
            System.out.println("Train is SAFE for operation.");
        }
        else
        {
            System.out.println("Train is UNSAFE due to cargo violation.");
        }
        System.out.println("\nGoods Bogie List:");
        goodsBogies.forEach(System.out::println);
    }
}
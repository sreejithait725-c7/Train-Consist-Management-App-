import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
public class TrainConsistManagement
{
    public static void main(String[] args)
    {
        List<UC7> bogies = new ArrayList<>();
        bogies.add(new UC7("Sleeper", 72));
        bogies.add(new UC7("AC Chair", 56));
        bogies.add(new UC7("First Class", 24));
        bogies.sort(Comparator.comparingInt(UC7::getCapacity));
        System.out.println("Sorted Bogies by Capacity:");
        for (UC7 b : bogies)
        {
            System.out.println(b.getName() + " -> " + b.getCapacity());
        }
    }
}
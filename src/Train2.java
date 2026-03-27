import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
public class Train2
{
    public static void main(String[] args)
    {
        List<UC13> bogies = new ArrayList<>();
        for (int i = 1; i <= 100000; i++)
        {
            bogies.add(new UC13("Sleeper", i % 100));
        }
        long loopStart = System.nanoTime();
        List<UC13> loopFiltered = new ArrayList<>();
        for (UC13 b : bogies) {
            if (b.capacity > 60) {
                loopFiltered.add(b);
            }
        }
        long loopEnd = System.nanoTime();
        long loopDuration = loopEnd - loopStart;
        long streamStart = System.nanoTime();
        List<Bogie> streamFiltered = bogies.stream()
                .filter(b -> b.capacity > 60)
                .collect(Collectors.toList());
        long streamEnd = System.nanoTime();
        long streamDuration = streamEnd - streamStart;
        System.out.println("Loop Filtering Result Size: " + loopFiltered.size());
        System.out.println("Stream Filtering Result Size: " + streamFiltered.size());
        System.out.println("Loop Execution Time (ns): " + loopDuration);
        System.out.println("Stream Execution Time (ns): " + streamDuration);
    }
}
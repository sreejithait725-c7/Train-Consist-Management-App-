import java.util.*;
import java.util.stream.Collectors;
class Bogie
{
    String type;
    int capacity;
    Bogie(String type, int capacity)
    {
        this.type = type;
        this.capacity = capacity;
    }
    @Override
    public String toString()
    {
        return "Bogie{" +
                "type='" + type + '\'' +
                ", capacity=" + capacity +
                '}';
    }
}

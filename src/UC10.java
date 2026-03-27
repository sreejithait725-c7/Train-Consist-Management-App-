import java.util.*;
import java.util.stream.Collectors;
class UC10
{
    String type;
    int capacity;
    UC10(String type, int capacity)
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
import java.util.*;
import java.util.stream.Collectors;
class PassengerBogie
{
    String type;
    int capacity;
    PassengerBogie(String type, int capacity)
    {
        this.type = type;
        this.capacity = capacity;
    }
    @Override
    public String toString()
    {
        return "PassengerBogie{" +
                "type='" + type + '\'' +
                ", capacity=" + capacity +
                '}';
    }
}

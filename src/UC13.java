import java.util.*;
import java.util.stream.Collectors;
class UC13 {
    String type;
    int capacity;
    UC13(String type, int capacity)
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

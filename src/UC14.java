class InvalidCapacityException extends Exception
{
    public InvalidCapacityException(String message)
    {
        super(message);
    }
}
class UC14
{
    String type;
    int capacity;
    UC14(String type, int capacity) throws InvalidCapacityException
    {
        if (capacity <= 0)
        {
            throw new InvalidCapacityException("Capacity must be greater than zero");
        }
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
public class Train14
{
    public static void main(String[] args)
    {
        try
        {
            PassengerBogie sleeper = new PassengerBogie("Sleeper", 50);
            System.out.println("Created: " + sleeper);

            PassengerBogie acChair = new PassengerBogie("AC Chair", 80);
            System.out.println("Created: " + acChair);

            PassengerBogie invalid = new PassengerBogie("First Class", 0);
            System.out.println("Created: " + invalid);
        }
        catch (InvalidCapacityException e)
        {
            System.out.println("Error creating bogie: " + e.getMessage());
        }
        System.out.println("Program continues safely...");
    }
}
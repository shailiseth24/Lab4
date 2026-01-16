
interface Motor
{
    int capacity = 5;
    void run();
    void consume();
}
class WashingMachine implements Motor
{
    public void run()
    {
        System.out.println("Washing Machine motor is running");
    }
    public void consume() {
        System.out.println("Washing Machine motor consumes electricity");
    }
}
public class interfaceimply
{
    public static void main(String[] args)
    {
        WashingMachine wm = new WashingMachine();
        wm.run();
        wm.consume();
        System.out.println("Capacity of the motor is " + wm.capacity);
    }
}

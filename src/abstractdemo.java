import java.util.Scanner;
abstract class Student
{
    int rollno;
    long regno;

    void getInput() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rollno: ");
        rollno = sc.nextInt();
        System.out.print("Enter regno: ");
        regno = sc.nextLong();
    }

    abstract void course();
}

class Kiitian extends Student
{
    void course()
    {
        System.out.println("Course - B.Tech. (Computer Science & Engg)");
    }

    void display() {
        System.out.println("Rollno - " + rollno);
        System.out.println("Registration no - " + regno);
        course();
    }
}

public class abstractdemo
{
    public static void main(String[] args)
    {
        Kiitian k = new Kiitian();
        k.getInput();
        k.display();
    }
}

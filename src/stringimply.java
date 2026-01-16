import java.util.*;
public class stringimply
{
    public static void main()
{
    String st1,st2,sb1,sb2;
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter String1");
    st1=sc.nextLine();
    System.out.println("Enter String2");
    st2=sc.nextLine();
    System.out.println("Enter substring1");
    sb1=sc.nextLine();
    System.out.println("Enter substring2");
    sb2=sc.nextLine();
    if(st1.contains(sb1) && st2.contains(sb2))
        System.out.println(sb1+sb2);
    else
        System.out.println("Substring not found");
}
}

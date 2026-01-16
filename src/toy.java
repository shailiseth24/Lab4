import java.util.*;
public class toy
{
    public static void main()
        {
            int n, toyid[], q[], p[], amt=0;
            String name[];
            Scanner sc=new Scanner(System.in);
            Scanner sc1=new Scanner(System.in);
            System.out.println("Enter the total number of toy details: ");
            n=sc.nextInt();
            toyid= new int[n];
            q= new int[n];
            p= new int[n];
            name= new String[n];
            for(int i=0;i<n;i++)
            {
                System.out.println("Enter toy id: ");
                toyid[i]=sc.nextInt();
                System.out.println("Enter toy name: ");
                name[i]=sc1.nextLine();
                System.out.println("Enter toy quantity: ");
                q[i]=sc.nextInt();
                System.out.println("Enter toy price: ");
                p[i]=sc.nextInt();
                amt=amt+p[i]*q[i];
            }
            for(int i=0;i<n;i++)
                {
                System.out.println("Toy Id: "+toyid[i]);
                System.out.println("Toy Name: "+name[i]);
                System.out.println("Toy Quantity: "+q[i]);
                System.out.println("Toy Price: "+p[i]);
                }
            System.out.println("Total amount: "+amt);

        }

}

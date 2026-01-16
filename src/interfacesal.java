import java.util.*;
interface Employee
{
    void earnings();

    void deductions();

    void bonus();
}

    abstract class Manager implements Employee
    {
        double basic;

        Manager(double basic) {
            this.basic = basic;
        }

        public void earnings() {
            double da = 0.80 * basic;
            double hra = 0.15 * basic;
            double totalEarnings = basic + da + hra;
            System.out.println("Earnings - " + (int) totalEarnings);
        }

        public void deductions() {
            double pf = 0.12 * basic;
            System.out.println("Deduction - " + (int) pf);
        }
    }

    class Substaff extends Manager
    {

        Substaff(double basic) {
            super(basic);
        }

        public void bonus() {
            double bonusAmount = 0.50 * basic;
            System.out.println("Bonus - " + (int) bonusAmount);
        }
    }

    public class interfacesal
    {
        public static void main(String[] args)
        {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Basic Salary: ");
            double basicSalary = sc.nextDouble();

            Substaff s = new Substaff(basicSalary);

            s.earnings();
            s.deductions();
            s.bonus();
        }
    }

package packageprogram.Marketing;

import packageprogram.General.employee;

import java.util.Scanner;

public class sales extends employee {

    public sales(int id, String name, double basic) {
        super(id, name, basic);
    }

    public double tallowance() {
        return 0.05 * earnings();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the employee id and employee name:");
        int id = sc.nextInt();
        String name = sc.next();

        System.out.println("Enter the basic salary:");
        double basic = sc.nextDouble();

        sales s = new sales(id, name, basic);

        double total = s.earnings() + s.tallowance();

        System.out.println("The emp id of the employee is " + s.getEmpId());
        System.out.println("The total earning is " + total);
    }
}

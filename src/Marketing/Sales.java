package Marketing;

import General.Employee;

public class Sales extends Employee {

    public Sales(int empid, String ename, double basic) {
        super(empid, ename, basic);
    }

    public double tallowance() {
        return 0.05 * earnings();
    }

    public static void main(String[] args) {
        Sales s = new Sales(123, "Amit", 1000);

        double total = s.earnings() + s.tallowance();

        System.out.println("The emp id of the employee is " + s.empid);
        System.out.println("The total earning is " + total);
    }
}

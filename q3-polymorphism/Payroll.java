// Name: Joseph Sackey | Student ID: 22471518 | Question 3
public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        // "h" and "c" are new variables that already have the subclass type
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + h.getHoursWorked() + " hours";
        }
        if (e instanceof CommissionEmployee c) {
            return String.format("%s sold GHS %.2f", c.getName(), c.getSalesTotal());
        }
        return e.getName() + " is on a fixed amount";
    }
}

// Name: Joseph Sackey | Student ID: 22471518 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua Owusu", "S001", 4500),
            new HourlyEmployee("Yaw Asante", "H001", 20, 170),
            new CommissionEmployee("Efua Darko", "C001", 2000, 30000, 0.05),
            new Intern("Kwame Addo", "I001")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }
        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}

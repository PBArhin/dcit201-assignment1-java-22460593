// Name: PAOLO BUABENG ARHIN
// Student ID: 22460593
// Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua Frimpong", "S001", 4500),
            new HourlyEmployee("Kwame Asante", "S002", 25, 170),
            new CommissionEmployee("Abena Ofori", "S003", 2000, 30000, 0.05),
            new Intern("Yaw Darko", "S004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }

        // edge case: exactly 160 hours, so no overtime
        System.out.println(new HourlyEmployee("Efua Sam", "S005", 25, 160));
    }
}

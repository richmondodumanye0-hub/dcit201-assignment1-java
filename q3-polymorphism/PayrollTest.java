// Name: Richmond Odumanye
// Student ID: 22474236
// Question: Q3: Polymorphism

public class PayrollTest {

    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Akosua Mensah", "STF-001", 4500.0),
                new HourlyEmployee("Kwesi Appiah", "STF-002", 25.0, 175.0),
                new CommissionEmployee("Esi Boateng", "STF-003", 2000.0, 15000.0, 0.08),
                new Intern("Yaw Owusu", "STF-004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee sample = staff[1];
        System.out.printf("Bonus (10%%) for %s: GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample));
        System.out.printf("Bonus (15%%) for %s: GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample, 15.0));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
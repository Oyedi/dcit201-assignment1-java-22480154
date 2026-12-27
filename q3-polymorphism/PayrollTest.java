// Name: NANCY OYEDI TEYE | Student ID: 22480154 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "ST001", 5000),
            new HourlyEmployee("Kojo Asare", "ST002", 20, 175),
            new CommissionEmployee("Esi Boateng", "ST003", 2500, 10000, 0.05),
            new Intern("Yaw Owusu", "ST004")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
            System.out.println(Payroll.describe(employee));
        }
        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("10%% bonus for Ama: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus for Ama: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));
    }
}

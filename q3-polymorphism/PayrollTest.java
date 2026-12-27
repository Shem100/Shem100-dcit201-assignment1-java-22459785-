// NAME: AGYEKUM MICHEAL SHEM
// STUDENT ID: 22459785
// QUESTION:3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Ama Mensah", "ST001", 5000),
                new HourlyEmployee("Kojo Asare", "ST002", 30, 170),
                new CommissionEmployee("Esi Boateng", "ST003", 2000, 10000, 0.05),
                new Intern("Yaw Owusu", "ST004")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
            System.out.println(Payroll.describe(employee));
        }

        System.out.printf("%nTotal payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));
        System.out.printf("10%% bonus for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0], 15));
    }
}

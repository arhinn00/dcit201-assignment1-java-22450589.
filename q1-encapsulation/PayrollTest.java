public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];
        staff[0] = new Employee("Nana Kwame", "ST-01", 3500);
        staff[1] = new HourlyEmployee("Abena Osei", "ST-02", 22, 168);
        staff[2] = new CommissionEmployee("Kojo Antwi", "ST-03", 1800, 12000, 0.05);
        staff[3] = new Intern("Adwoa Mensah", "ST-04");

        for (int i = 0; i < staff.length; i++) {
            System.out.println(staff[i]);
            System.out.println(Payroll.describe(staff[i]));
        }

        System.out.println("Total: " + Payroll.totalPayroll(staff));
        System.out.println("Bonus 10%: " + Payroll.calculateBonus(staff[0]));
        System.out.println("Bonus 15%: " + Payroll.calculateBonus(staff[0], 15));
    }
}
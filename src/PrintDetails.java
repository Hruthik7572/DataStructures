public class PrintDetails {
    public static void main(String[] args) {
        EmployeeDetails e = new FullTimeEmployee("Hruthik", 2,1000);

        e.calculateSalary(100000);
        e.printDetailsOfEmployee();
    }
}

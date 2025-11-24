public class PartTimeEmployee extends EmployeeDetails{
    double bonus;
    public PartTimeEmployee(String e_name, int e_ID, double bonus) {
        super(e_name, e_ID);
        this.bonus = bonus;
    }
    @Override
    public void calculateSalary(double salary){
        double Full_Time_Salary = salary + bonus;
    }
}

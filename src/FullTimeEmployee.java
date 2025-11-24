public class FullTimeEmployee extends EmployeeDetails{
    double bonus;
    public FullTimeEmployee(String e_name, int e_I, double bonus) {
        super(e_name,e_I);
        this.bonus = bonus;
    }
    @Override
    public void calculateSalary(double salary){

        e_salary = salary + bonus;

    }
    @Override
    public void printDetailsOfEmployee(){
        System.out.println("Employee Name:"+e_name+"Employee ID:"+e_ID+"Employee Salary"+e_salary);
    }

}

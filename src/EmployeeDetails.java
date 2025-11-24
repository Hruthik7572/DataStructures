    public class EmployeeDetails extends Employee {
        String e_name;
        int e_ID;
        double e_salary;
        @Override
        public void calculateSalary(double salary){
            this.e_salary = salary;
//            System.out.println(e_salary);
        }
        public EmployeeDetails(String e_name, int e_ID) {
            this.e_name = e_name;
            this.e_ID = e_ID;
        }
        public void printDetailsOfEmployee(){
            System.out.println("Employee Name:"+e_name+"Employee ID:"+e_ID+"Employee Salary"+e_salary);
        }


    }

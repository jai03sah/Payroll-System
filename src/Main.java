//package Employee;

import java.util.ArrayList;
import java.util.HashMap;

abstract class Employee {

    private String name;
    private int id;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public int getId() {
        return id;
    }

    public abstract double calculateSalary();

    @Override
    public String toString(){
        return "Employee.Employee[Name =" + name + ", Id="+id+", salary="+calculateSalary()+"]";
    }
}

class FullTimEmployee extends Employee{

    int monthlySalary;

    public FullTimEmployee(String name, int id, int monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee{

    private int hoursWorked;
    private int hourly;

    public PartTimeEmployee(String name, int id, int hoursWorked, int hourly) {
        super(name, id);
        this.hoursWorked = hoursWorked;
        this.hourly = hourly;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked*hourly;
    }
}

class PayrollSystem{

    HashMap<Integer, Employee> employeeList;

    public PayrollSystem(){
          employeeList = new HashMap<>();
    }


    public void addEmployee(int key, Employee employee){
        employeeList.put(key, employee);
    }

    public Employee getEmployee(int id){

          return employeeList.get(id);
    }

    public Employee removeEmployee(int id){

          if(!employeeList.containsKey(id)){
              return null;
          }
          return employeeList.get(id);
    }

    public void displayEmployeeList(){

         for(Employee employee: employeeList.values()){
             System.out.println(employee.toString());
         }
    }
}


public class Main{
    public static void main(String[] args){
        PayrollSystem payrollSystem = new PayrollSystem();
        FullTimEmployee emp1 = new FullTimEmployee("Jai", 1, 50000);
        FullTimEmployee emp2 = new FullTimEmployee("Aditya", 2, 70000);
        PartTimeEmployee emp3 = new PartTimeEmployee("aman", 3, 6, 500);
        PartTimeEmployee emp4 = new PartTimeEmployee("baby", 4, 8, 400);
        payrollSystem.addEmployee(1, emp1);
        payrollSystem.addEmployee(2, emp2);
        payrollSystem.addEmployee(3, emp3);
        payrollSystem.addEmployee(4, emp4);
        payrollSystem.displayEmployeeList();

    }
}


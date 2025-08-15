package CollectionFramework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Employee implements Comparable<Employee>{

    private String firstName;
    private  String lastName;

    private int salary;

    private int age;

    public Employee(String firstName, String lastName, int salary, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
        this.age = age;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public int compareTo(Employee o) {
        //return this.getFirstName().compareTo(o.getFirstName());
        return this.getSalary() - o.getSalary();
    }

    @Override
    public String toString() {
        return "Employee{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", salary=" + salary +
                ", age=" + age +
                '}';
    }   //it gives Object some meaningful representation
}


class EmployeeSort{

    public static void main(String[] args) {
        List<Employee> employeeList = new ArrayList<>();
        Employee emp1 = new Employee("Java", "Program", 100000, 35);
        Employee emp3 = new Employee("Xyz", "6454", 65000, 32);
        Employee emp4 = new Employee("Def", "5432", 50000, 20);
        Employee emp5 = new Employee("Test", "9090", 120000, 30);
        Employee emp2 = new Employee("Abcd", "1232", 50000, 25);

        employeeList.add(emp1);
        employeeList.add(emp3);
        employeeList.add(emp4);
        employeeList.add(emp5);
        employeeList.add(emp2);

        //sort for loop
        System.out.println("Before sorting "+employeeList);   //Java Abcd Xyz Def Test

        Collections.sort(employeeList);

        System.out.println("After sorting "+employeeList); // Abcd Def Java Test Xyz    //Abcd Def Xyz Java Test
        //emp2   emp4   emp3   emp1   emp5
        //emp2 or emp4
    }
}


package CollectionFramework;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

 class EmployeeComparator{

    private String firstName;
    private  String lastName;

    private int salary;

    private int age;

    public EmployeeComparator(String firstName, String lastName, int salary, int age) {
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
    public String toString() {
        return "EmployeeComparator{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", salary=" + salary +
                ", age=" + age +
                '}';
    }   //it gives Object some meaningful representation
}


class FirstNameComparator implements Comparator<EmployeeComparator>{

    @Override
    public int compare(EmployeeComparator o1, EmployeeComparator o2) {
        return o1.getFirstName().compareTo(o2.getFirstName());
    }
}

class LastNameComparator implements Comparator<EmployeeComparator>{

    @Override
    public int compare(EmployeeComparator o1, EmployeeComparator o2) {
        return o1.getLastName().compareTo(o2.getLastName());
    }
}

public class ComparatorSorting {
    public static void main(String[] args) {
        List<EmployeeComparator> employeeList = new ArrayList<>();
        EmployeeComparator emp1 = new EmployeeComparator("Java", "Program", 100000, 35);
        EmployeeComparator emp3 = new EmployeeComparator("Xyz", "2454", 65000, 32);
        EmployeeComparator emp4 = new EmployeeComparator("Def", "9090", 50000, 20);
        EmployeeComparator emp5 = new EmployeeComparator("Test", "program", 120000, 30);
        EmployeeComparator emp2 = new EmployeeComparator("Abcd", "9899", 85000, 25);

        employeeList.add(emp1);
        employeeList.add(emp3);
        employeeList.add(emp4);
        employeeList.add(emp5);
        employeeList.add(emp2);


        System.out.println("Before sorting "+employeeList);   //Java Abcd Xyz Def Test
        FirstNameComparator firstNameComparator = new FirstNameComparator();

        Collections.sort(employeeList, firstNameComparator);  //

        System.out.println("After sorting using firstNameComparator "+employeeList); // Abcd Def Java Test Xyz    //Abcd Def Xyz Java Test

        LastNameComparator lastNameComparator = new LastNameComparator();

        Collections.sort(employeeList, lastNameComparator);  //
        System.out.println("After sorting using latNameComparator "+employeeList);

        Comparator<EmployeeComparator> salaryComparator =  new Comparator<EmployeeComparator>() {
            @Override
            public int compare(EmployeeComparator o1, EmployeeComparator o2) {
                return o1.getSalary()-o2.getSalary();
            }
        };

        Collections.sort(employeeList, salaryComparator);  //Database side
        System.out.println("After sorting using salaryComparator "+employeeList);
    }

}

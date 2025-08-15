package Encapsulation;

class Employee{
    private int empId;
    private String empName;
    private String address;
    private double salary;

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}

public class JavaEncapsulation {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        e1.setEmpId(100);
        e1.setEmpName("Emp");
        e1.setAddress("Pune");
        e1.setSalary(900.0);

        System.out.println("Get details of Employee e1 "+ e1.getEmpId() + " "+ e1.getEmpName()
                + " "+ e1.getAddress() + " "+ e1.getSalary());

        e1.setSalary(120000);

        System.out.println("Get details of Employee e1 "+ e1.getEmpId() + " "+ e1.getEmpName()
                + " "+ e1.getAddress() + " "+ e1.getSalary());
    }

}

package Java8;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Student {
    private String name;
    private String address;
    private long salary;

    public Student(String name, String address, long salary) {
        this.name = name;
        this.address = address;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public long getSalary() {
        return salary;
    }

    public void setSalary(long salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", salary=" + salary +
                '}';
    }
}
public class StudentList {

    public static void main(String[] args) {
        List<Student> studentList = new ArrayList<>();
        studentList.add(new Student("Java", "Pune", 10000));
        studentList.add(new Student("Govind", "Hingoli", 50000));
        studentList.add(new Student("Pallavi", "Haveli", 55000));
        studentList.add(new Student("Anjali", "latur", 120000));
        studentList.add(new Student("Anuja", "Akluj", 190000));
        studentList.add(new Student("Pragati", "Ambejogai", 18000));
        studentList.add(new Student("Sandhya", "Satara", 11000));

        //I want to print name of all students
        List<String> nameList = studentList.stream().map(Student::getName).collect(Collectors.toList());
        nameList.stream().forEach(System.out::println);
    }
}

package com.sliit.badcode;

public class Employee {
    public int id;
    public String name;
    public String dept;
    public double salary;

    public Employee(int i, String n, String d, double s) {
        id = i;
        name = n;
        dept = d;
        salary = s;
    }

    public String tostrng() {
        return id + " - " + name + " - " + dept + " - " + salary;
    }
}

package com.demo;

public class Employee {
   protected int id;
    protected String name;
    protected double salary;
    public Employee(){

    }
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public String display(){
        return (id+" "+name+" "+salary);
    }
}

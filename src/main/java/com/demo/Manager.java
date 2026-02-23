package com.demo;

public class Manager extends Employee{
    protected double bonus;

    public Manager(int id, String name, double salary, double bonus) {
        super(id, name, salary);
        this.bonus = bonus;
    }
    @Override
    public String display(){
       return super.display()+" "+this.bonus;
    }
}

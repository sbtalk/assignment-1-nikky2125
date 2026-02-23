package com.demo;

public class Main {
    static void main() {
    Employee emp=new Employee(100,"Nikki",60000);
        System.out.println(emp.display());
    Manager m=new Manager(120,"NIharika",70000,50000);
        System.out.println(m.display());

        Employee e = new Manager(130, "chinni", 80000, 10000);
        System.out.println(e.display());

    }
}

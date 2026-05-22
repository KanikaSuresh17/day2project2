package com.day3project2.models;

public class Intern extends Staff {
    private double stipend;

    public Intern(int staffId,
            String name,
            double stipend) {

        super(staffId, name);

        this.stipend = stipend;
    }

    @Override
    public double calculateSalary() {

        return stipend;
    }

    public double calculateTax() {

        return 0;
    }

    @Override
    public void displayDetails() {

        System.out.println("=========== Intern ==========");
        System.out.println("Staff ID   : " + getStaffId());
        System.out.println("Name       : " + getName());
        System.out.println("Stipend    : " + stipend);
        System.out.println("Tax        : " + calculateTax());
        System.out.println("Net Salary : " + calculateSalary());

        System.out.println("-----------------------------");
    }
}

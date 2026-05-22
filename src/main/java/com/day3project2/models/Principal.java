package com.day3project2.models;

public class Principal extends Teacher {
    private double allowance;

    public Principal(int staffId,
            String name,
            String subject,
            double baseSalary,
            double incentive,
            double allowance) {

        super(staffId, name, subject, baseSalary, incentive);

        this.allowance = allowance;
    }

    @Override
    public double calculateSalary() {

        return super.calculateSalary() + allowance;
    }

    @Override
    public void displayDetails() {

        System.out.println("========= Principal =========");
        System.out.println("Staff ID    : " + getStaffId());
        System.out.println("Name        : " + getName());
        System.out.println("Allowance   : " + allowance);
        System.out.println("Salary  : " + calculateSalary());

        System.out.println("-----------------------------");
    }
}

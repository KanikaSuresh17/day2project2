package com.day3project2.services;

import com.day3project2.models.Staff;
import java.util.ArrayList;

public class StaffService {

    private ArrayList<Staff> staffList = new ArrayList<>();

    // Add staff
    public void addStaff(Staff staff) {

        staffList.add(staff);
    }

    // Display all
    public void displayAllStaff() {

        for (Staff staff : staffList) {

            staff.displayDetails();
        }
    }

    // Total salary payout
    public double calculateTotalPayout() {

        double total = 0;

        for (Staff staff : staffList) {

            total += staff.calculateSalary();
        }

        return total;
    }
}

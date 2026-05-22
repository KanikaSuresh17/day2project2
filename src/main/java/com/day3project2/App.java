package com.day3project2;

import com.day3project2.models.AdminStaff;
import com.day3project2.models.Intern;
import com.day3project2.models.Teacher;
import com.day3project2.services.StaffService;
import com.day3project2.models.*;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        StaffService service = new StaffService();

        Teacher t1 = new Teacher(
                101,
                "Arun",
                "Maths",
                40000,
                5000);

        AdminStaff a1 = new AdminStaff(
                201,
                "Kumar",
                30000,
                10,
                500);

        Principal p1 = new Principal(
                301,
                "Ravi",
                "Physics",
                70000,
                10000,
                20000);

        Intern i1 = new Intern(
                401,
                "Priya",
                15000);

        // Add staff
        service.addStaff(t1);
        service.addStaff(a1);
        service.addStaff(p1);
        service.addStaff(i1);

        // Display
        service.displayAllStaff();

        // Total payout
        System.out.println("Total Salary Payout = "
                + service.calculateTotalPayout());
    }

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mainn;

/**
 *
 * @author KINGDOM
 */
public class Mainn {

    public static void main(String[] args) {

        FullTimeEmployee emp1 = new FullTimeEmployee(
                "Ahmed", 101, 10000
        );

        PartTimeEmployee emp2 = new PartTimeEmployee(
                "Omar", 102, 50, 100
        );

        // Full Time Employee

        System.out.println("===== Full Time Employee =====");

        emp1.displayInfo();

        System.out.println("Salary: " + emp1.calculateSalary());

        System.out.println("Bonus: " + emp1.calculateBonus());


        // Part Time Employee

        System.out.println("\n===== Part Time Employee =====");

        emp2.displayInfo();

        System.out.println("Salary: " + emp2.calculateSalary());

        System.out.println("Overtime Pay: " + emp2.calculateOvertimePay());

    }
}
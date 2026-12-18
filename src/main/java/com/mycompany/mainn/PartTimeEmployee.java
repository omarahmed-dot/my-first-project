/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mainn;

/**
 *
 * @author KINGDOM
 */
public class PartTimeEmployee extends Employee implements OvertimeEligible {

    double hoursWorked;
    double hourlyRate;

    public PartTimeEmployee(String name, int employeeId, double hoursWorked, double hourlyRate) {
        super(name, employeeId);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }

    @Override
    public double calculateOvertimePay() {

        if (hoursWorked > 40) {
            return (hoursWorked - 40) * hourlyRate * 1.5;
        } else {
            return 0;
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Hourly Rate: " + hourlyRate);
    }
}

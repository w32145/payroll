package org.example;
public class Calculator {
    
    public int hours;
    public int dependents;

    private Double payRate = 16.78;
    private double gross = 0;

    private double deductions = 0;

    final private double SocSec = 0.06;
    final private double FedTax = 0.14;
    final private double SI = 0.05;

    final public double union = 10.0;
    public double insurance = 15.0;
    public boolean negativePayFlag = false;

    public Calculator(int hours, int dependents, double payRate) {
        this.hours = hours;
        this.dependents = dependents;
        this.payRate = payRate;

        if (dependents >= 3) {
            insurance = 35;
        }
    }

    public double getGross() {
        if (hours > 40) {
            gross += (hours - 40) * payRate * 1.5;
            gross += payRate * 40;
        }
        else {
            gross += payRate * hours;
         }
        return gross;
    }

    public double getDeductions() {
        deductions += SocSec * gross;
        deductions += FedTax * gross;
        deductions += SI * gross;
        deductions += union;
        deductions += insurance;

        if (deductions > gross) {
            negativePayFlag = true;
            deductions -= union;
            deductions -= insurance;
        }

        return deductions;
    }
}
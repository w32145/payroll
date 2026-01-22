package org.example;

import java.util.Scanner;

public class App {
  public static void main(String[] args) {
    System.out.println("Welcome to the Payroll Program!\n");

    Scanner scanner = new Scanner(System.in);

    System.out.print("How many hours did you work this week? ");
    int hours = scanner.nextInt();

    int dependents;
    do {
    System.out.print("How many children do you have? ");
    dependents = scanner.nextInt();
    }
    while (dependents < 0);

    double payRate;
    do {
    System.out.print("What is your hourly pay? ");
    payRate = scanner.nextDouble();
    }
    while (payRate <= 0);
    scanner.close();

    System.out.println("\nPayroll Stub: ");
    
    Calculator calc = new Calculator(hours, dependents, payRate);

    double gross = calc.getGross();
    double deductions = calc.getDeductions();
    double net = gross - deductions;

    System.out.println("Hours:   " + hours);
    System.out.println(" Rate:    $ " + payRate + "/hr");
    System.out.printf("%nGross:    $ %.2f", gross);

    System.out.println();

    System.out.printf("%nDeductions:    $ %.2f", deductions);

    System.out.println();

    System.out.printf("%nNet:    $ %.2f", net);

    System.out.println();

    if (calc.negativePayFlag) {
      System.out.println("Employee still owes: ");
      System.out.printf("%nUnion:    $ %.2f", calc.union);
      System.out.printf("%n  Ins:    $ %.2f", calc.insurance);
    }

    System.out.println("\nThank you for using the Payroll Program!");
  }
}
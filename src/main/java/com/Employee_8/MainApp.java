package com.Employee_8;

import java.util.Scanner;



public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       
        EmployeeController controller =
                new EmployeeController();

        while (true) {
        	 System.out.println("************************************");
            System.out.println("1.Add");
            System.out.println("2.Display");
            System.out.println("3.Get By ID");
            System.out.println("4.Update Salary");
            System.out.println("5.Delete");
            System.out.println("6.Exit");
            System.out.println("*************************************");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:

                    System.out.println(
                            "Enter id name department salary");

                    Employee e = new Employee(
                            sc.nextInt(),
                            sc.next(),
                            sc.next(),
                            sc.nextDouble());

                    controller.save(e);

                    break;

                case 2:

                    controller.displayAll();

                    break;

                case 3:

                    System.out.println("Enter ID");

                    controller.getById(sc.nextInt());

                    break;

                case 4:

                    System.out.println(
                            "Enter ID and New Salary");

                    controller.updateSalary(
                            sc.nextInt(),
                            sc.nextDouble());

                    break;

                case 5:

                    System.out.println("Enter ID");

                    controller.deleteEmployee(
                            sc.nextInt());

                    break;

                case 6:

                    System.exit(0);
            }
        }
    }
}
package gym;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Staff> staffList = new ArrayList<>();

        while (true) {
            System.out.println("\n--- GYM MANAGEMENT MENU ---");
            System.out.println("1. Add Trainer");
            System.out.println("2. Add Cleaner");
            System.out.println("3. Show All Staff");
            System.out.println("0. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter name: ");
                String name = sc.nextLine();

                System.out.print("Enter salary: ");
                double salary = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter specialty: ");
                String specialty = sc.nextLine();

                staffList.add(new Trainer(name, salary, specialty));
                System.out.println("Trainer added!");

            } else if (choice == 2) {
                System.out.print("Enter name: ");
                String name = sc.nextLine();

                System.out.print("Enter salary: ");
                double salary = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter shift: ");
                String shift = sc.nextLine();

                staffList.add(new Cleaner(name, salary, shift));
                System.out.println("Cleaner added!");

            } else if (choice == 3) {
                for (Staff s : staffList) {
                    System.out.println(s);
                    s.work();   // polymorphism

                    if (s instanceof Trainer) {
                        ((Trainer) s).train();
                    } else if (s instanceof Cleaner) {
                        ((Cleaner) s).clean();
                    }
                }

            } else if (choice == 0) {
                System.out.println("Program finished");
                break;
            }
        }
    }
}

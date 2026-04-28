import java.util.*;
import java.io.*;

public class ElectricitySystem {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add\n2.View\n3.Update\n4.Delete\n5.Generate Bill\n6.Exit");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Address: ");
                    String address = sc.nextLine();

                    System.out.print("Enter Units: ");
                    int units = sc.nextInt();

                    Customer c = new Customer(id, name, address, units);
                    FileHandler.addCustomer(c);
                    break;

                case 2:
                    FileHandler.viewCustomers();
                    break;

                case 3:
                    System.out.print("Enter ID to update: ");
                    int uid = sc.nextInt();

                    System.out.print("Enter new units: ");
                    int newUnits = sc.nextInt();

                    FileHandler.updateCustomer(uid, newUnits);
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    int did = sc.nextInt();

                    FileHandler.deleteCustomer(did);
                    break;

                case 5:
                    System.out.print("Enter Units: ");
                    int u = sc.nextInt();

                    double bill = Bill.calculate(u);
                    System.out.println("Total Bill = " + bill);
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }
}
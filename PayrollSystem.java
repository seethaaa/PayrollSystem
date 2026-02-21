import java.util.*;
import java.io.*;

class Employee {
    int id;
    String name;
    double basic;
    public Employee() {
    }

    public Employee(int i, String n, double s) {
        id = i;
        name = n;
        basic = s;
    }

    public double getNet() {
        double hra = basic * 0.20;
        double da = basic * 0.10;
        return basic + hra + da;
    }
    public double getNet(double bonus) {
        return getNet() + bonus;
    }
}

public class PayrollSystem {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        while (choice != 4) {
            System.out.println("\n--- MY PAYROLL SYSTEM ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Show All Records");
            System.out.println("3. Search by ID");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                System.out.print("Enter Name: ");
                String name = sc.next();
                System.out.print("Enter Salary: ");
                double sal = sc.nextDouble();

                // Writing to file (Requirement 4)
                FileWriter fw = new FileWriter("employees.txt", true);
                fw.write(id + "," + name + "," + sal + "\n");
                fw.close();
                System.out.println("Done saving!");

            } else if (choice == 2) {
                System.out.println("\nAll Employees:");
                File f = new File("employees.txt");
                Scanner reader = new Scanner(f);

                while (reader.hasNextLine()) {
                    String line = reader.nextLine();
                    String[] data = line.split(",");

                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    double sal = Double.parseDouble(data[2]);

                    Employee temp = new Employee(id, name, sal);
                    System.out.println("ID: " + temp.id + " | Name: " + temp.name + " | Net: " + temp.getNet());
                }
                reader.close();

            } else if (choice == 3) {
                System.out.print("Enter ID to search: ");
                int sid = sc.nextInt();
                File f = new File("employees.txt");
                Scanner reader = new Scanner(f);
                boolean found = false;

                while (reader.hasNextLine()) {
                    String line = reader.nextLine();
                    String[] data = line.split(",");
                    if (Integer.parseInt(data[0]) == sid) {
                        System.out.println("MATCH FOUND: " + data[1] + " earns " + data[2]);
                        found = true;
                        break;
                    }
                }
                if (found == false) {
                    System.out.println("No employee with that ID.");
                }
                reader.close();
            }
        }
        System.out.println("Program ended.");
    }
}
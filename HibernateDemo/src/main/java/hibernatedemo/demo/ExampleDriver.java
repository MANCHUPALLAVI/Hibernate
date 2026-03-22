/*package hibernatedemo.demo;

import java.util.Scanner;
import hibernatedemo.entity.Principall;
import hibernatedemo.entity.Schooll;
import hibernatedemo.entity.Studentsss;

public class ExampleDriver
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Schooll service = new Schooll();

        System.out.println("\n===== CRUD MENU =====");
        System.out.println("1. Save");
        System.out.println("2. Fetch");
        System.out.println("3. Update");
        System.out.println("4. Delete");

        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();

        switch (choice)
        {
            case 1:
                // Principal
                Principall p = new Principall();
                p.setId(1);
                p.setName("Dr. Sharma");
                p.setAge(50);

                // School
                Schooll school = new Schooll();
                school.setId(101);
                school.setName("Velammal School");
                school.setYear(2025);
                school.setPrincipal(p);

                // Students
                Studentsss s1 = new Studentsss();
                s1.setId(201);
                s1.setName("Pallavi");
                s1.setAge(20);

                Studentsss s2 = new Studentsss();
                s2.setId(202);
                s2.setName("Manchu");
                s2.setAge(21);

                // Assign Relations
                s1.setSchool(school);
                s1.setPrincipal(p);

                s2.setSchool(school);
                s2.setPrincipal(p);

                // Add Students to School + Principal
                school.addStudent(s1);
                school.addStudent(s2);

                p.addStudent(s1);
                p.addStudent(s2);

                // Save
                service.saveSchool(school);
                break;

            case 2:
                System.out.print("Enter School ID: ");
                service.fetchSchool(sc.nextInt());
                break;

            case 3:
                System.out.print("Enter School ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Name: ");
                String newName = sc.nextLine();

                service.updateSchool(id, newName);
                break;

            case 4:
                System.out.print("Enter School ID: ");
                service.deleteSchool(sc.nextInt());
                break;

            default:
                System.out.println("❌ Invalid Choice!");
        }

        sc.close();
    }
}*/


package hibernatedemo.demo;

import java.util.Scanner;

import hibernatedemo.entity.Principall;
import hibernatedemo.entity.Schooll;
import hibernatedemo.entity.Studentsss;

public class ExampleDriver
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Service service = new Service();

        System.out.println("\n===== CRUD MENU =====");
        System.out.println("1. Save");
        System.out.println("2. Fetch");
        System.out.println("3. Update");
        System.out.println("4. Delete");

        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();

        switch (choice)
        {
            case 1:
                Principall p = new Principall();
                p.setId(1);
                p.setName("Dr. Sharma");
                p.setAge(50);

                Schooll school = new Schooll();
                school.setId(101);
                school.setName("Velammal School");
                school.setYear(2025);
                school.setPrincipal(p);

                Studentsss s1 = new Studentsss();
                s1.setId(201);
                s1.setName("Pallavi");
                s1.setAge(20);

                Studentsss s2 = new Studentsss();
                s2.setId(202);
                s2.setName("Manchu");
                s2.setAge(21);

                // Relations
                s1.setSchool(school);
                s1.setPrincipal(p);

                s2.setSchool(school);
                s2.setPrincipal(p);

                school.addStudent(s1);
                school.addStudent(s2);

                p.addStudent(s1);
                p.addStudent(s2);

                service.saveSchool(school);
                break;

            case 2:
                System.out.print("Enter School ID: ");
                service.fetchSchool(sc.nextInt());
                break;

            case 3:
                System.out.print("Enter School ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Name: ");
                String newName = sc.nextLine();

                service.updateSchool(id, newName);
                break;

            case 4:
                System.out.print("Enter School ID: ");
                service.deleteSchool(sc.nextInt());
                break;

            default:
                System.out.println("❌ Invalid Choice!");
        }

        sc.close();
    }
}


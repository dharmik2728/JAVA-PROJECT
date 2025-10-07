import java.util.*;

abstract class Person {
    String name;
    int age;
    String id;

    Person(String name, int age, String id) {
        this.name = name;
        this.age = age;
        this.id = id;
    }

    abstract void displayDetails();
}

class Student extends Person {
    String course;
    double marks;

    Student(String name, int age, String id, String course, double marks) {
        super(name, age, id);
        this.course = course;
        this.marks = marks;
    }

    void displayDetails() {
        System.out.println("Student ID: " + id + ", Name: " + name + ", Age: " + age + ", Course: " + course + ", Marks: " + marks);
    }
}

class Teacher extends Person {
    String subject;
    double salary;

    Teacher(String name, int age, String id, String subject, double salary) {
        super(name, age, id);
        this.subject = subject;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("Teacher ID: " + id + ", Name: " + name + ", Age: " + age + ", Subject: " + subject + ", Salary: " + salary);
    }
}

class RecordManager {
    private final ArrayList<Person> records = new ArrayList<>();

    void addPerson(Person p) {
        records.add(p);
    }

    void displayAll() {
        if (records.isEmpty()) {
            System.out.println("No records available.");
            return;
        }
        for (Person p : records) {
            p.displayDetails();
        }
    }

    void searchById(String id) {
        for (Person p : records) {
            if (p.id.equals(id)) {
                p.displayDetails();
                return;
            }
        }
        System.out.println("Record not found.");
    }

    void deleteById(String id) {
        Iterator<Person> it = records.iterator();
        while (it.hasNext()) {
            Person p = it.next();
            if (p.id.equals(id)) {
                it.remove();
                System.out.println("Record deleted successfully.");
                return;
            }
        }
        System.out.println("Record not found.");
    }
}

public class Div23Management {
    static {
        System.out.println("Welcome to DIV-23 Management System!");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RecordManager manager = new RecordManager();

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. Add Teacher");
            System.out.println("3. Display All");
            System.out.println("4. Search by ID");
            System.out.println("5. Delete by ID");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Enter ID: ");
                    String sid = sc.nextLine();
                    System.out.print("Enter Name: ");
                    String sname = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int sage = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();
                    manager.addPerson(new Student(sname, sage, sid, course, marks));
                    System.out.println("Student added successfully.");
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    String tid = sc.nextLine();
                    System.out.print("Enter Name: ");
                    String tname = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int tage = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Subject: ");
                    String subject = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();
                    manager.addPerson(new Teacher(tname, tage, tid, subject, salary));
                    System.out.println("Teacher added successfully.");
                    break;

                case 3:
                    manager.displayAll();
                    break;

                case 4:
                    System.out.print("Enter ID to search: ");
                    String sidSearch = sc.nextLine();
                    manager.searchById(sidSearch);
                    break;

                case 5:
                    System.out.print("Enter ID to delete: ");
                    String sidDelete = sc.nextLine();
                    manager.deleteById(sidDelete);
                    break;

                case 6:
                    System.out.println("Exiting system. Goodbye!");
                    sc.close();
                    System.gc();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}

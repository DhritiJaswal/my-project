import java.io.*;
import java.util.*;

// --- Part B: Student ---
class Student implements Serializable {
    int studentID;
    String name;
    double grade;

    public Student(int studentID, String name, double grade) {
        this.studentID = studentID;
        this.name = name;
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "Student ID: " + studentID + ", Name: " + name + ", Grade: " + grade;
    }
}

// --- Part C: Employee ---
class Employee implements Serializable {
    int id;
    String name;
    String designation;
    double salary;

    public Employee(int id, String name, String designation, double salary) {
        this.id = id;
        this.name = name;
        this.designation = designation;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Designation: " + designation + ", Salary: " + salary;
    }
}

class AppendableObjectOutputStream extends ObjectOutputStream {
    public AppendableObjectOutputStream(OutputStream out) throws IOException {
        super(out);
    }

    @Override
    protected void writeStreamHeader() throws IOException {
        File file = new File("employees.dat");
        if (file.length() == 0) super.writeStreamHeader();
        else reset();
    }
}

// --- Main Program ---
public class CombinedProgram {
    static final String EMP_FILE = "employees.dat";
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n--- Combined Java Program ---");
            System.out.println("1. Sum of Integers (Autoboxing/Unboxing)");
            System.out.println("2. Student Serialization/Deserialization");
            System.out.println("3. Employee Management System");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1: sumIntegers(); break;
                case 2: studentSerialization(); break;
                case 3: employeeMenu(); break;
                case 4: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 4);
    }

    // --- Part A ---
    static void sumIntegers() {
        System.out.println("Enter integers separated by space:");
        String input = sc.nextLine();
        String[] tokens = input.split("\\s+");
        ArrayList<Integer> numbers = new ArrayList<>();
        for (String t : tokens) numbers.add(Integer.parseInt(t)); // autoboxing
        int sum = 0;
        for (Integer n : numbers) sum += n; // unboxing
        System.out.println("Sum: " + sum);
    }

    // --- Part B ---
    static void studentSerialization() {
        System.out.print("Enter Student ID: "); int id = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Name: "); String name = sc.nextLine();
        System.out.print("Enter Grade: "); double grade = sc.nextDouble(); sc.nextLine();
        Student student = new Student(id, name, grade);

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("student.dat"))) {
            oos.writeObject(student);
            System.out.println("Student serialized successfully!");
        } catch (IOException e) { System.out.println("Error: " + e.getMessage()); }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("student.dat"))) {
            Student s = (Student) ois.readObject();
            System.out.println("Deserialized Student: " + s);
        } catch (IOException | ClassNotFoundException e) { System.out.println("Error: " + e.getMessage()); }
    }

    // --- Part C Menu ---
    static void employeeMenu() {
        int ch;
        do {
            System.out.println("\n--- Employee Menu ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Back to Main Menu");
            System.out.print("Choice: "); ch = sc.nextInt(); sc.nextLine();
            switch (ch) {
                case 1: addEmployee(); break;
                case 2: displayEmployees(); break;
                case 3: break;
                default: System.out.println("Invalid choice!");
            }
        } while (ch != 3);
    }

    static void addEmployee() {
        System.out.print("Enter Employee ID: "); int id = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Name: "); String name = sc.nextLine();
        System.out.print("Enter Designation: "); String desig = sc.nextLine();
        System.out.print("Enter Salary: "); double sal = sc.nextDouble(); sc.nextLine();
        Employee emp = new Employee(id, name, desig, sal);

        try (ObjectOutputStream oos = new AppendableObjectOutputStream(new FileOutputStream(EMP_FILE, true))) {
            oos.writeObject(emp);
            System.out.println("Employee added!");
        } catch (IOException e) { System.out.println("Error: " + e.getMessage()); }
    }

    static void displayEmployees() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(EMP_FILE))) {
            System.out.println("\n--- Employee List ---");
            while (true) {
                Employee emp = (Employee) ois.readObject();
                System.out.println(emp);
            }
        } catch (EOFException e) { } // end of file
        catch (IOException | ClassNotFoundException e) { System.out.println("Error: " + e.getMessage()); }
    }
}

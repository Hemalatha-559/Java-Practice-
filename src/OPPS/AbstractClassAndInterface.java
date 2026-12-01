package OPPS;
//Problem 1 (Abstract Classes)
abstract class Employee003 {
    String name;
    int EmpID;

    public Employee003(String name, int EmpID) {
        this.name = name;
        this.EmpID = EmpID;
    }

    abstract public void CalculateSalary();

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + EmpID);
    }
}

class FullTimeEmployee extends Employee003 {
    int NoOfMonths;
    double amount;

    public FullTimeEmployee(String name, int EmpID, int NoOfMonths, double amount) {
        super(name, EmpID);
        this.NoOfMonths = NoOfMonths;
        this.amount = amount;
    }

    public void CalculateSalary() {
        System.out.println("Work time : Full Time");
        System.out.println("The salary is: " + (NoOfMonths * amount));
        System.out.println();
    }
}

class partTimeEmployee extends Employee003 {
    int NoOfHours;
    double amount;

    public partTimeEmployee(String name, int EmpID, int NoOfHours, double amount) {
        super(name, EmpID);
        this.NoOfHours = NoOfHours;
        this.amount = amount;
    }

    public void CalculateSalary() {
        System.out.println("Work time : Part Time");
        System.out.println("The salary is: " + (NoOfHours * amount));
        System.out.println();
    }
}

// Problem 2 (Abstract Classes)
abstract class shape01 {
    abstract public void calculateArea();
}

class circle extends shape01 {
    int radius;

    public circle(int radius) {
        this.radius = radius;
    }

    public void calculateArea() {
        System.out.println("The area of Circle is: " + (2 * 3.14 * radius));
    }
}

class Rectangle extends shape01 {
    int length;
    int breadth;

    public Rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    public void calculateArea() {
        System.out.println("The area of Rectangle is: " + (length * breadth));
    }
}

// Problem 3 (Abstract Classes and Interfaces)
abstract class Notification {
    String Recipient;
    String Message;

    public Notification(String Recipient, String Message) {
        this.Recipient = Recipient;
        this.Message = Message;
    }

    abstract public void send();

    public void displayMessage() {
        System.out.println(Message + " for " + Recipient);
    }
}

class EmailNotification extends Notification {

    EmailNotification(String Recipient, String Message) {
        super(Recipient, Message);
    }

    public void send() {
        System.out.println("Message from Email!");
    }
}

class SMSNotification extends Notification {

    SMSNotification(String Recipient, String Message) {
        super(Recipient, Message);
    }

    public void send() {
        System.out.println("Message from SMS!");
    }
}

class PushNotification extends Notification {

    PushNotification(String Recipient, String Message) {
        super(Recipient, Message);
    }

    public void send() {
        System.out.println("Message pushed!");
    }
}

// Problem 4 (Interfaces)
interface Printable {
    void printDetails();
}

class Student008 implements Printable {
    String name;
    int USN;

    public Student008(String name, int USN) {
        this.name = name;
        this.USN = USN;
    }

    public void printDetails() {
        System.out.println("Name of Student: " + name);
        System.out.println("Student ID: " + USN);
    }
}

class Book003 implements Printable {
    String title;
    String author;

    public Book003(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public void printDetails() {
        System.out.println("Name of the book: " + title);
        System.out.println("Author of the book: " + author);
    }
}

// Problem 5 (Interfaces)
interface Camera {
    default void charge() {
        System.out.println("Phone charged !");
    }

    void takePhoto();
}

interface MusicPlayer {
    void playMusic();
}

interface GPS {
    void navigate();
}

class SmartPhone implements Camera, MusicPlayer, GPS {
    public void takePhoto() {
        System.out.println("Taking photo...");
    }

    public void playMusic() {
        System.out.println("Playing Music...");
    }

    public void navigate() {
        System.out.println("Navigating through maps...");
    }

}

// Problem 6 (Abstract Classes and Interfaces)
abstract class Person004 {
    String name;
    int age;

    Person004(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void displayDetails01() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    abstract void displayRole();
}

interface ExamParticipant {
    void takeExam();
}

interface Attendance {
    void markAttendance();
}

class Student009 extends Person004 implements ExamParticipant, Attendance {
    public Student009(String name, int age) {
        super(name, age);
    }

    public void displayRole() {
        System.out.println("Role: Student");
    }

    public void takeExam() {
        System.out.println("Taking Exam...");
    }

    public void markAttendance() {
        System.out.println("Attendance marked!");
    }
}

class Teacher005 extends Person004 implements Attendance {
    public Teacher005(String name, int age) {
        super(name, age);
    }

    public void displayRole() {
        System.out.println("Role: Teacher");
    }

    public void markAttendance() {
        System.out.println("Mark the Attendance");
    }
}

public class AbstractClassAndInterface {
    public static void main(String[] args) {
        // problem 1
        System.out.println("---------Problem 1---------");
        FullTimeEmployee f1 = new FullTimeEmployee("Harika", 8901, 8, 900000.00);
        f1.displayDetails();
        f1.CalculateSalary();
        partTimeEmployee p1 = new partTimeEmployee("Hema", 6573, 46, 50000.00);
        p1.displayDetails();
        p1.CalculateSalary();
        System.out.println();

        // problem 2
        System.out.println("---------Problem 2---------");
        circle c1 = new circle(6);
        c1.calculateArea();
        Rectangle r1 = new Rectangle(67, 89);
        r1.calculateArea();
        System.out.println();

        // problem 3
        System.out.println("---------Problem 3---------");
        Notification n = new EmailNotification("Harika", "Hello!! How are you ?");
        n.send();
        n.displayMessage();

        System.out.println();

        n = new SMSNotification("Harika", "Hello!! How are you ?");
        n.send();
        n.displayMessage();

        System.out.println();

        n = new PushNotification("Harika", "Hello!! How are you ?");
        n.send();
        n.displayMessage();
        System.out.println();

        // problem 4
        System.out.println("---------Problem 4---------");
        Student008 stu1 = new Student008("Harika", 1067);
        stu1.printDetails();
        Book003 bo1 = new Book003("Too good too be true", "Prajktha Kholi");
        bo1.printDetails();
        System.out.println();

        // problem 5
        System.out.println("---------Problem 5---------");
        SmartPhone sma = new SmartPhone();
        sma.charge();
        sma.takePhoto();
        sma.playMusic();
        sma.navigate();
        System.out.println();

        // problem 6
        System.out.println("---------Problem 6---------");
        Student009 stu = new Student009("Harika", 19);
        stu.displayDetails01();
        stu.displayRole();
        stu.takeExam();
        stu.markAttendance();
        Teacher005 t = new Teacher005("Hema", 25);
        t.displayDetails01();
        t.displayRole();
        t.markAttendance();
        System.out.println();

    }
}

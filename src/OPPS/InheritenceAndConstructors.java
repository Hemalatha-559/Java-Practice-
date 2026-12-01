package OPPS;
//Problem 1 (Inheritance and Constructors)
class Person {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("age: " + age);
    }
}

class Employeee extends Person {
    int EmpID;
    double salary;

    public Employeee(String name, int age, int EmpID, double salary) {
        super(name, age);
        this.EmpID = EmpID;
        this.salary = salary;
    }

    public void displayEmployee() {
        super.displayPerson();
        System.out.println("Employee ID: " + EmpID);
    }
}

class Manager extends Employeee {
    String department;

    public Manager(String name, int age, int EmpID, double salary, String department) {
        super(name, age, EmpID, salary);
        this.department = department;
    }

    public void displayManager() {
        super.displayEmployee();
        System.out.println("Department: " + department);
    }
}

class Employeee001 {
    String name;
    int empID;
    double salary;

    public Employeee001(String name, int empID, double salary) {
        this.name = name;
        this.empID = empID;
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Employee Id: " + empID);
        System.out.println("Salary: " + salary);
    }
}

class Teacher extends Employeee001 {
    String Subject;
    int teachHrs;

    public Teacher(String name, int empID, double salary, String Subject, int teachHrs) {
        super(name, empID, salary);
        this.Subject = Subject;
        this.teachHrs = teachHrs;
    }

    public void Displayteacher() {
        super.displayDetails();
        System.out.println("Subject: " + Subject);
        System.out.println("teaching Hours: " + teachHrs);
        System.out.println();
    }
}

class Developer extends Employeee001 {
    String ProgramLang;
    int ProjectComp;

    public Developer(String name, int empID, double salary, String ProgramLang, int ProjectComp) {
        super(name, empID, salary);
        this.ProgramLang = ProgramLang;
        this.ProjectComp = ProjectComp;
    }

    public void DisplayDeveloper() {
        super.displayDetails();
        System.out.println("Programming Language: " + ProgramLang);
        System.out.println("Projects Completed: " + ProjectComp);
    }
}

// Problem 3 (Method Overloading)
class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public double add(double a, double b) {
        return a + b;
    }
}

// Problem 4 (Method Overriding)
class Animal {
    public void sound() {
        System.out.println("Animals make sounds");
    }
}

class Dog extends Animal {
    @Override
    public void sound() {
        System.out.println("Dogs bark");
    }
}

class Cat extends Animal {
    @Override
    public void sound() {
        System.out.println("Cat Meows");
    }
}

class Cow extends Animal {
    @Override
    public void sound() {
        System.out.println("COw Mooow's");
    }
}

// Problem 5 (Polymorphism)
class Payment {
    double amount;
    String mode;

    public Payment(double amount, String mode) {
        this.amount = amount;
        this.mode = mode;
    }

    public void pay(double amount) {
        System.out.println("Amount: " + amount + " Payed!");
        System.out.println("Paid Through " + mode);
        System.out.println();
    }
}

class UPI extends Payment {
    int PhoneNo;

    public UPI(double amount, String mode, int PhoneNo) {
        super(amount, mode);
        this.PhoneNo = PhoneNo;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Amount: " + amount + " payed through UPI");
        System.out.println("Paid Through " + mode);
        System.out.println("Phone Number: " + PhoneNo);
        System.out.println();
    }
}

class CreditCard extends Payment {
    int CreditID;

    public CreditCard(double amount, String mode, int CreditID) {
        super(amount, mode);
        this.CreditID = CreditID;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Amount: " + amount + " payed through Credit Card");
        System.out.println("Paid Through " + mode);
        System.out.println("Credited ID: " + CreditID);
        System.out.println();
    }
}

class NetBanking extends Payment {
    int TransferID;

    public NetBanking(double amount, String mode, int TransferID) {
        super(amount, mode);
        this.TransferID = TransferID;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Amount: " + amount + " payed through Net Banking");
        System.out.println("Paid Through " + mode);
        System.out.println("Transfer ID: " + TransferID);
        System.out.println();
    }
}

public class InheritenceAndConstructors {
    public static void main(String[] args) {
        // problem 1
        System.out.println("---------Problem 1---------");
        Manager m1 = new Manager("Harika", 19, 1103, 90000.00, "Tech");
        m1.displayManager();
        System.out.println();

        // problem 2
        System.out.println("---------Problem 2---------");
        Teacher t1 = new Teacher("Ashwini", 1189, 70000.00, "Programming in JAVA", 45);
        Developer d1 = new Developer("Harika", 1103, 90000.00, "JAVA", 4);
        t1.Displayteacher();
        d1.DisplayDeveloper();
        System.out.println();

        // problem 3 (Method Overloading)
        System.out.println("---------Problem 3---------");
        Calculator c1 = new Calculator();
        System.out.println(c1.add(90, 80));
        System.out.println(c1.add(76, 89, 23));
        System.out.println(c1.add(908.647, 896.575));
        System.out.println();

        // problem 4 (Method Overriding)
        System.out.println("---------Problem 4---------");
        Animal a;
        a = new Dog();
        a.sound();
        a = new Cat();
        a.sound();
        a = new Cow();
        a.sound();
        System.out.println();

        // problem 5 (Polymorphism)
        System.out.println("---------Problem 5---------");
        Payment p;
        p = new UPI(800.00, "UPI", 906786);
        p.pay(800.00);
        p = new CreditCard(700.0, "Credit Card", 48539);
        p.pay(700.0);
        p = new NetBanking(534.576, "NetBanking", 48589);
        p.pay(534.576);
    }
}

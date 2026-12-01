
package OPPS;
class Student {
    String name;
    int USN;
    int age;
    int marks;

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("USN: " + USN);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);

    }
}

class BankAccount {
    String accountHolder;
    int accountNumber;
    double balance;

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Amount: " + amount + " has been deposited to account number " + accountNumber + "\n"
                + "Current balance is: " + balance);
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("insufficeint Balance!");
        } else {
            balance -= amount;
            System.out.println("Amount: " + amount + " has been withrawn from account number " + accountNumber + "\n"
                    + "Current balance is: " + balance);
        }
    }

    public void displayBalance() {
        System.out.println("Your current balance is: " + balance);
    }
}

class Student01 {
    String name;
    int USN;
    int sub1;
    int sub2;
    int sub3;
    public int total;
    public double avg;

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("USN: " + USN);
        System.out.println("Subject 1 marks: " + sub1);
        System.out.println("Subject 2 marks: " + sub2);
        System.out.println("Subject 3 marks: " + sub3);
    }

    public void totalMarks() {
        total = sub1 + sub2 + sub3;
        System.out.println("Total Marks: " + total);
    }

    public void average() {
        avg = total / 3.00;
        System.out.println("Average Marks: " + avg);
    }

    public void result() {
        if (avg > 55) {
            System.out.println("Passed ! Congralatutions !!");
        } else {
            System.out.println("Failed ! Try again next time! ");
        }
    }
}

class Employee {
    private String name;
    private int eID;
    private double salary;

    public String setName() {
        name = "Harika";
        return name;
    }

    public int setID() {
        eID = 101;
        return eID;
    }

    public double setSalary() {
        salary = 1000000.00;
        return salary;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return eID;
    }

    public double getSalary() {
        return salary;
    }
}

class BankAccount01 {
    private int accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount01(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Amount: " + amount + " deposited to your account");
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Amount: " + amount + " withdrawn from your account");
        } else {
            System.out.println("Insuffcient Balance");
        }
    }

    public double getBalance() {
        return balance;
    }
}

class Book {
    private int BookID;
    private String title;
    private String author;
    private double price;

    public Book() {
        price = 499.99;
    }

    public Book(int BookID, String title, String author) {
        this.BookID = BookID;
        this.title = title;
        this.author = author;
    }

    public int getBookID() {
        return BookID;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int setBookID() {
        BookID = 101;
        return BookID;
    }

    public String setTitle() {
        title = "Too good to be true";
        return title;
    }

    public String setAuthor() {
        author = "Prajktha Kholi";
        return author;
    }

    public double setPrice() {
        price = 299.99;
        return price;
    }

    public void display() {
        System.out.println("The Book ID: " + BookID);
        System.out.println("Book title: " + title);
        System.out.println("Author of the Book: " + author);
        System.out.println("Book Price: " + price);
        System.out.println();
    }
}

public class ClassesOjects {
    public static void main(String[] args) {
        // Problem 1: Student
        System.out.println("--------Practice Problem 01--------");
        Student s1 = new Student();
        s1.name = "Harika";
        s1.USN = 101;
        s1.age = 19;
        s1.marks = 100;
        s1.display();
        Student s2 = new Student();
        s2.name = "Hemalatha";
        s2.USN = 102;
        s2.age = 19;
        s2.marks = 100;
        s2.display();
        System.out.println();
        System.out.println();

        // Problem 2: Bank Account
        System.out.println("--------Practice Problem 02--------");
        BankAccount b1 = new BankAccount();
        b1.accountHolder = "Harika";
        b1.accountNumber = 9841;
        b1.balance = 90000.00;
        b1.displayBalance();
        b1.deposit(10000.00);
        b1.withdraw(20000.00);
        System.out.println();
        System.out.println();

        // Problem 3: Student
        System.out.println("--------Practice Problem 03--------");
        Student01 s01 = new Student01();
        s01.name = "Harika";
        s01.USN = 101;
        s01.sub1 = 90;
        s01.sub2 = 98;
        s01.sub3 = 99;
        s01.display();
        s01.totalMarks();
        s01.average();
        s01.result();
        System.out.println();
        System.out.println();

        // Problem 4: Employee
        System.out.println("--------Practice Problem 04--------");
        Employee e1 = new Employee();
        e1.setName();
        e1.setID();
        e1.setSalary();
        System.out.println(e1.getName());
        System.out.println(e1.getId());
        System.out.println(e1.getSalary());
        System.out.println();
        System.out.println();

        // Problem 5: Bank Account
        System.out.println("--------Practice Problem 05--------");
        BankAccount01 b01 = new BankAccount01(11099, "Harika", 80000.00);
        System.out.println("The current balance is: " + b01.getBalance());
        b01.deposit(60000.00);
        System.out.println("The current balance is: " + b01.getBalance());
        b01.withdraw(20.00);
        System.out.println("The current balance is: " + b01.getBalance());
        System.out.println();
        System.out.println();

        // Problem 6: Book
        System.out.println("--------Practice Problem 06--------");
        Book b02 = new Book();
        b02.setBookID();
        b02.setTitle();
        b02.setAuthor();
        b02.display();
        Book b002 = new Book(102, "few things left unsaid", "Sudeep Nagarkar");
        b002.setPrice();
        b002.display();

    }
}

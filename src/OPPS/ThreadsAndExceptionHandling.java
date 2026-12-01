package OPPS;

import java.util.*;

// Problem 1 (Threads)
class NumberThread extends Thread {
    public void run() {
        System.out.println("Number Thread");
        for (int i = 0; i < 10; i++) {
            System.out.println(i);
        }
    }
}

// Problem 2 (Threads)
class EvenThread implements Runnable {
    public void run() {
        for (int i = 2; i <= 20; i += 2) {
            System.out.println(i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

class OddThread implements Runnable {
    public void run() {
        for (int i = 1; i <= 19; i += 2) {
            System.out.println(i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

// Problem 3 (Threads)
class Study implements Runnable {
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Studying Java...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

class Assignment implements Runnable {
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Completing assignment...");
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

class Break implements Runnable {
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Taking a break...");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

// Problem 4 (Threads)
class MyThread extends Thread {
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

// Problem 5 (Threads)
class AssignmentThread extends Thread {
    public void run() {
        System.out.println("Assignment started");
        for (int i = 0; i < 3; i++) {
            System.out.println("Working...");
        }
        System.out.println("Assignment Completed");
    }
}

// Problem 6 (Threads)
class StudyThread extends Thread {
    public void run() {
        System.out.println("Current thread: " + currentThread().getName());
        for (int i = 0; i < 5; i++) {
            System.out.println("Studying Java");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

// Renamed from AssignmentThread to avoid duplicate class error
class CollegeAssignmentThread extends Thread {
    public void run() {
        System.out.println("Current thread: " + currentThread().getName());
        for (int i = 0; i < 5; i++) {
            System.out.println("Completing Assignment");
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

class BreakThread extends Thread {
    public void run() {
        System.out.println("Current thread: " + currentThread().getName());
        for (int i = 0; i < 3; i++) {
            System.out.println("Taking Break");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

// Problem 8 - Renamed from Student to avoid package-level duplicate error
class StudentValidation {
    String name;
    int marks;

    public StudentValidation(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public void display() {
        System.out.println("Name: " + name);
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Enter valid marks between 0 to 100");
        } else {
            System.out.println("Marks: " + marks);
        }
    }
}

// Problem 9 - Renamed from BankAccount to avoid package-level duplicate error
class CustomerBankAccount {
    String accountHolder;
    double balance;

    public CustomerBankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid Amount");
        } else {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid Amount");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient Balance");
        }
        balance -= amount;
    }

    public void displayBalance() {
        System.out.println("The current Balance: " + balance);
    }
}

public class ThreadsAndExceptionHandling {
    public static void main(String[] args) {

        // Problem 1 (Threads)
        System.out.println("---------Problem 1---------");
        NumberThread numThread = new NumberThread();
        numThread.start();
        System.out.println();

        // Problem 2
        System.out.println("---------Problem 2---------");
        EvenThread evenRunnable = new EvenThread();
        Thread evenThread = new Thread(evenRunnable);
        evenThread.start();

        OddThread oddRunnable = new OddThread();
        Thread oddThread = new Thread(oddRunnable);
        oddThread.start();
        System.out.println();

        // Problem 3
        System.out.println("---------Problem 3---------");
        Study studyRunnable = new Study();
        Thread studyThread3 = new Thread(studyRunnable);
        studyThread3.start();

        Assignment assignRunnable = new Assignment();
        Thread assignThread3 = new Thread(assignRunnable);
        assignThread3.start();

        Break breakRunnable = new Break();
        Thread breakThread3 = new Thread(breakRunnable);
        breakThread3.start();
        System.out.println();

        // Problem 4
        System.out.println("---------Problem 4---------");
        MyThread customThread = new MyThread();
        customThread.setName("NumberThread");
        customThread.setPriority(10);
        System.out.println("The current thread name is: " + customThread.getName());
        System.out.println("The priority of the thread is: " + customThread.getPriority());
        customThread.start();
        System.out.println();

        // Problem 5
        System.out.println("---------Problem 5---------");
        System.out.println("Student waiting for Assignment...");
        AssignmentThread assignThread5 = new AssignmentThread();
        assignThread5.start();
        try {
            assignThread5.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }
        System.out.println("Assignment submitted!");
        System.out.println("Student goes to sleep.");
        System.out.println();

        // Problem 6
        System.out.println("---------Problem 6---------");
        StudyThread collegeStudy6 = new StudyThread();
        CollegeAssignmentThread collegeAssign6 = new CollegeAssignmentThread();
        BreakThread collegeBreak6 = new BreakThread();

        collegeStudy6.start();
        collegeAssign6.start();
        collegeBreak6.start();

        try {
            collegeAssign6.join();
            collegeStudy6.join();
            collegeBreak6.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }
        System.out.println("All College tasks completed!");
        System.out.println();

        // Problem 7
        System.out.println("---------Problem 7---------");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers: ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        try {
            int result = num1 / num2;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by 0");
        } finally {
            System.out.println("Program Completed");
        }
        System.out.println();

        // Problem 8
        System.out.println("---------Problem 8---------");
        sc.nextLine(); // Clears leftover newline from nextInt() above
        System.out.println("Enter the name and marks of Student:");
        String studentName = sc.nextLine();
        int studentMarks = sc.nextInt();

        StudentValidation studentObj = new StudentValidation(studentName, studentMarks);
        try {
            studentObj.display();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Student validation process completed");
        }
        System.out.println();

        // Problem 9
        System.out.println("---------Problem 9---------");
        CustomerBankAccount bankAcc = new CustomerBankAccount("Harika", 10000.00);
        try {
            bankAcc.displayBalance();
            bankAcc.deposit(5680.86);
            bankAcc.displayBalance();
            bankAcc.withdraw(56405.90);
            bankAcc.displayBalance();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Program completed");
        }
        System.out.println();

        sc.close();
    }
}

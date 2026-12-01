package college;

public class Person {
    public String name;
   public int age;
   public Person(String name,int age){
    this.name=name;
    this.age=age;
   }
   public void display(){
    System.out.println("Name: "+name);
    System.out.println("Age: "+age);
   }
   public void work(){
    System.out.println("Person is working");
   }
}

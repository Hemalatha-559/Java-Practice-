package college;
public class Teacher extends Person{
    public String Subject;
    public Teacher(String name, int age,String Subject){
        super(name,age);
        this.Subject=Subject;
    }
    @Override 
    public void display(){
        super.display();
        System.out.println("Subject: "+Subject);
    }
    @Override 
    public void work(){
        System.out.println("teacher is teaching");
        System.out.println();
    }

 } 
import college.Person;
import college.Developer;
import college.Teacher;
public class App {
    public static void main(String[] args) throws Exception {
        Person p=new Teacher("Anitha",36,"Math");
        p.display();
        p.work();
        Person p1=new Developer("Sunitha",26,"Java");
        p1.display();
        p1.work();
    }
}

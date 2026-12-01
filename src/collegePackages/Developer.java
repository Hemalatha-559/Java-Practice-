package college;
public class Developer extends Person{
    public String DevelopLang;
    public Developer(String name,int age,String DevelopLang){
        super(name,age);
        this.DevelopLang=DevelopLang;
    }
    @Override
    public void display(){
        super.display();
        System.out.println("Developer Language: "+DevelopLang);
    }
    @Override 
    public void work(){
        System.out.println("Developer is writing code");
        System.out.println();
    }
}


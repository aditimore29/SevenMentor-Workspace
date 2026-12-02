package Constructor_Prac;

public class Myclass3 {

    
    String name;
    int age;
    char gen;
    
    public static void main(String[] args) {
        
    	Myclass3 ob = new Myclass3();
        ob.Info();
        Myclass3 ob2 = new Myclass3("Pramod",32,'M');
        ob2.Info();
        Myclass3 ob3 = new Myclass3("Sahil",21,'M');
        ob3.Info();
    }
    public Myclass3() {
        name="Rajat";
        age=45;
        gen='M';
    }
    public Myclass3(String Name,int Age,char Gen) 
    {
        name=Name;
        age=Age;
        gen=Gen;
    }
    
    public void Info() {
        System.out.println("The Name of the sstudent is"+name);
        System.out.println("The Age of the sstudent is"+ age);
        System.out.println("The Gender of the sstudent is"+ gen);
        System.out.println("===================================");
        
    }

}
package person;

public class Person {
    String name;
    int age;
    
    public Person( String name,int age){
         this.name=name;
         this.age=age;
    }

    public void categoryInfo(){
        if (age <=0) {
            System.out.println("you entered an invalid age");
        }else if (age <=5) {
        
            System.out.println(name+" "+ "is a child");
        }else if (age <=20) {
            System.out.println(name+" "+ "is a teenager");
            
        }else if (age <=50) {
            System.out.println(name+" "+ "is an adult");
            
        }else if (age >50) {
            System.out.println(name+" "+ "is a senior");
            
        }
    }
    
}
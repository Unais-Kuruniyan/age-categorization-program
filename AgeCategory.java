import person.Person;

public class AgeCategory {

    public static void main(String[] args) {
        Person person1 =new Person("Vinod",3);
        Person person2 =new Person("Mritul",4);
        Person person3 =new Person("BijuLal",18);
        Person person4 =new Person("Siyad",15);
        Person person5 =new Person("Rashid",50);
        Person person6 =new Person("Afeefa",85);
        Person person7 =new Person("Shaiba",75);
        Person person8 =new Person("Vyshnav",3);
        Person person9 =new Person("Riyas",16);
        Person person10 =new Person("Unais",21);
        Person person11=new Person("Faisal",45);
        Person person12=new Person("Jasila",55);

        person1 .categoryInfo();
        person2 .categoryInfo();
        person3 .categoryInfo();
        person4 .categoryInfo();
        person5 .categoryInfo();
        person6 .categoryInfo();
        person7 .categoryInfo();
        person8 .categoryInfo();
        person9 .categoryInfo();
        person10.categoryInfo();
        person11.categoryInfo();
        person12.categoryInfo();
    }
}
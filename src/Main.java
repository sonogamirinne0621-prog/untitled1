import PersonPackage.Person;
import StudentPackage.Student;

public class Main {

    public static void main(String[] args) {


        Person person = new Student(1,"xu",2024);
        Person otherPerson = new Person(2,"wang");

        /*
        多态
         */
        person.getInfo();
        System.out.println("\n");
        otherPerson.getInfo();
    }
}
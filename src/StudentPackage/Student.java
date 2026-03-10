package StudentPackage;

import PersonPackage.Person;

public class Student extends Person {

    private int grate;

    public Student(int id, String name, int grate) {
        super(id, name);
        this.grate = grate;
    }

    @Override
    public void getInfo() {
        System.out.println("ID:"+id);
        System.out.println("Name:"+name);
        System.out.println("Grate:"+grate);
    }
}

package javase;

import javase.model.Person;
import javase.model.Student;
import javase.model.Teacher;

public class TesterPerson {
    public static void main(String[] args) {
        Person p1 = new Person();
        p1.setAge(20);
        p1.setName("Lucie");
        p1.setSituation("Célibataire");

        System.out.println(p1);

        var p2 = new Person("Lucien",26,"Marié");
        System.out.println(p2);

        Object o = new Object();
        System.out.println(o.toString());

        var s1 = new Student();
        s1.setName("Yahya");
        s1.setAge(22);
        s1.setSituation("Incel");
        s1.setPromotion("B3 - DEV");

        System.out.println(s1);

        var t1 = new Teacher();
        t1.setName("Tarik");
        t1.setAge(35);
        t1.setSituation("Concubinage");
        t1.setCourse("Java - SE");
        System.out.println(t1);
    }
}

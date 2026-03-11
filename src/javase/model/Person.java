package javase.model;
/*
CLASSE EXEMPLE AVEC ENCAPSULATION
 */
public class Person {
    private String name;
    private Integer age;
    private String Situation;

    // Constructeur par défaut
    public Person() {
    }

    public Person(String name, Integer age, String situation) {
        this.name = name;
        this.age = age;
        Situation = situation;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSituation() {
        return Situation;
    }

    public void setSituation(String situation) {
        Situation = situation;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", Situation='" + Situation + '\'' +
                '}';
    }
}

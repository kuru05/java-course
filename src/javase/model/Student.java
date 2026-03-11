package javase.model;

public class Student extends Person{
    private String promotion;

    public Student() {
    }

    public Student(String name, Integer age, String situation, String promotion) {
        super(name, age, situation);
        this.promotion = promotion;
    }

    public String getPromotion() {
        return promotion;
    }

    public void setPromotion(String promotion) {
        this.promotion = promotion;
    }


    @Override
    public String toString() {
        return "Student{" +
                "Promotion='" + promotion + '\'' +
                "} " + super.toString();
    }
}

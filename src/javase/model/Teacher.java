package javase.model;

public class Teacher extends Person{
    private String course;

    public Teacher() {
    }

    public Teacher(String name, Integer age, String situation, String course) {
        super(name, age, situation);
        this.course = course;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "course='" + course + '\'' +
                "} " + super.toString();
    }
}

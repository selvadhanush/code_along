public class Student extends Person {
    private String grade;

    public Student(int id, String name, String grade) {
        super(id, name);  // call Person constructor
        this.grade = grade;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Grade: " + grade);
    }

    public int getId() {
        return id;
    }
}

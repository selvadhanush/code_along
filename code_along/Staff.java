public class Staff extends Person {
    private String role;

    public Staff(int id, String name, String role) {
        super(id, name);
        this.role = role;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Role: " + role);
    }
}

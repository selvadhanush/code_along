public class Main {
    public static void main(String[] args) {
        Student student = new Student(1, "Alice", "10th Grade");
        Teacher teacher = new Teacher(2, "Mr. Smith", "Mathematics");
        Staff staff = new Staff(3, "Bob", "Administrator");

        System.out.println("Student Details:");
        student.displayDetails();

        System.out.println("\nTeacher Details:");
        teacher.displayDetails();

        System.out.println("\nStaff Details:");
        staff.displayDetails();

        System.out.println("\nAttendance Record:");
        AttendanceRecord record = new AttendanceRecord(student.getId(), "2025-09-04", true);
        record.displayRecord();
    }
}


public class Main {
    public static void main(String[] args) {
        Instructor instructor = new Instructor("Dr. Kavitha");

        Course c1 = new Course("C101", "Java Basics", "Learn Java fundamentals", 30);
        instructor.addOrUpdateCourse(c1);

        Course c2 = new Course("C102", "OOP Concepts", "Understand Object-Oriented Programming", 25);
        instructor.addOrUpdateCourse(c2);

        // Update course C101
        Course c1Updated = new Course("C101", "Java Basics Updated", "Updated Java content", 35);
        instructor.addOrUpdateCourse(c1Updated);

        instructor.displayCourses();
    }
}

public class Course {
    String courseId;
    String title;
    String description;
    int duration;

    public Course(String courseId, String title, String description, int duration) {
        this.courseId = courseId;
        this.title = title;
        this.description = description;
        this.duration = duration;
    }

    public void displayCourse() {
        System.out.println("Course ID: " + courseId);
        System.out.println("Title: " + title);
        System.out.println("Description: " + description);
        System.out.println("Duration: " + duration + " hours");
        System.out.println("---------------------------");
    }
}
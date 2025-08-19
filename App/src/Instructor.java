
public class Instructor {
    String name;
    Course[] courses = new Course[10]; // max 10 courses
    int courseCount = 0;

    public Instructor(String name) {
        this.name = name;
    }

    public void addOrUpdateCourse(Course newCourse) {
        for (int i = 0; i < courseCount; i++) {
            if (courses[i].courseId.equals(newCourse.courseId)) {
                courses[i] = newCourse; // update existing course
                System.out.println("Course updated: " + newCourse.title);
                return;
            }
        }
        if (courseCount < courses.length) {
            courses[courseCount] = newCourse;
            courseCount++;
            System.out.println("Course added: " + newCourse.title);
        } else {
            System.out.println("Cannot add more courses.");
        }
    }

    public void displayCourses() {
        System.out.println("Courses by " + name + ":");
        for (int i = 0; i < courseCount; i++) {
            courses[i].displayCourse();
        }
    }
}
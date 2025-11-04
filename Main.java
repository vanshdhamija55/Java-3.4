class Course {
    private String courseName;
    public Course(String courseName) {
        this.courseName = courseName;
    }
    public String getCourseName() {
        return courseName;
    }
}

class Student {
    private Course course;
    public Student(Course course) {
        this.course = course;
    }
    public void showInfo() {
        System.out.println("Student is enrolled in course: " + course.getCourseName());
    }
}

class AppConfig {
    public Course courseBean() {
        return new Course("Java Spring Framework");
    }
    public Student studentBean() {
        return new Student(courseBean());
    }
}

public class Main {
    public static void main(String[] args) {
        AppConfig context = new AppConfig();
        Student student = context.studentBean();
        student.showInfo();
    }
}

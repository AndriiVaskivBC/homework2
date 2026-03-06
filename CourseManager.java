import java.util.ArrayList;

public class CourseManager {
    private ArrayList<Course> courses;

    public CourseManager() {
        this.courses = new ArrayList<>();
    }

    public void addCourse(Course course) {
        if (course == null || course.getCourseCode() == null || course.getCourseCode().trim().isEmpty()) {
            System.out.println("Error: course/courseCode is null or empty.");
            return;
        }
        if (findCourse(course.getCourseCode()) != null) {
            System.out.println("Error: Duplicate courseCode: " + course.getCourseCode());
            return;
        }
        courses.add(course);
    }

    public Course findCourse(String courseCode) {
        if (courseCode == null || courseCode.trim().isEmpty()) {
            return null;
        }
        for (Course c : courses) {
            if (c != null && courseCode.equals(c.getCourseCode())) {
                return c;
            }
        }
        return null;
    }

    // Returns all courses taught by a specific instructor.
    // I loop through the courses list and compare instructor names
    // ignoring case so that "Smith" and "smith" are treated the same.
    // I used "equalsIgnoreCase" because instructor names may have different capitalization or user mistake.

    public ArrayList<Course> getCoursesByInstructor(String instructor) {
        ArrayList<Course> result = new ArrayList<>();
        if (instructor == null) {
            return result;
        }

        for (Course c : courses) {
            if (c != null && instructor.equalsIgnoreCase(c.getInstructor())) {
                result.add(c);
            }
        }
        return result;
    }

    // available = not already enrolled + prereqs passed + not full
    public ArrayList<Course> getAvailableCourses(String studentId, StudentManager sm, EnrollmentManager em) {
        ArrayList<Course> result = new ArrayList<>();
        if (sm == null || em == null) {
            return result;
        }

        Student s = sm.findStudent(studentId);
        if (s == null) {
            return result;
        }

        ArrayList<Enrollment> studentEnrollments = em.getEnrollmentsByStudent(studentId);

        for (Course course : courses) {
            if (course == null) {
                continue;
            }

            if (isAlreadyEnrolled(studentEnrollments, course.getCourseCode())) {
                continue;
            }
            if (!prerequisitesMet(course, studentEnrollments)) {
                continue;
            }
            if (em.getEnrollmentCount(course.getCourseCode()) >= course.getMaxEnrollment()) {
                continue;
            }

            result.add(course);
        }

        return result;
    }

    private boolean isAlreadyEnrolled(ArrayList<Enrollment> enrollments, String courseCode) {
        if (enrollments == null || courseCode == null) {
            return false;
        }
        for (Enrollment e : enrollments) {
            if (e != null && courseCode.equals(e.getCourseCode())) {
                return true;
            }
        }
        return false;
    }

    private boolean prerequisitesMet(Course course, ArrayList<Enrollment> studentEnrollments) {
        ArrayList<String> prereqs = course.getPrerequisites();
        if (prereqs.isEmpty()) {
            return true;
        }

        for (String prereq : prereqs) {
            if (!hasPassedCourse(studentEnrollments, prereq)) {
                return false;
            }
        }
        return true;
    }

    private boolean hasPassedCourse(ArrayList<Enrollment> enrollments, String courseCode) {
        if (enrollments == null || courseCode == null) {
            return false;
        }

        for (Enrollment e : enrollments) {
            if (e == null) {
                continue;
            }
            if (!courseCode.equals(e.getCourseCode())) {
                continue;
            }
            if (e.getGrade() != null && e.isPassing()) {
                return true;
            }
        }
        return false;
    }

    public void printAllCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses.");
            return;
        }

        System.out.printf("%-10s %-25s %-7s %-18s %-6s %-20s%n",
                "Code", "Name", "Credits", "Instructor", "Max", "Prereqs");
        System.out.println("--------------------------------------------------------------------------------------");

        for (Course c : courses) {
            if (c == null) {
                continue;
            }
            System.out.printf("%-10s %-25s %-7d %-18s %-6d %-20s%n",
                    safe(c.getCourseCode()),
                    safe(c.getCourseName()),
                    c.getCredits(),
                    safe(c.getInstructor()),
                    c.getMaxEnrollment(),
                    c.getPrerequisites()
            );
        }
    }

    public int getTotalCourses() {
        return courses.size();
    }

    private String safe(String s) { 
        return s == null ? "" : s; 
    }
}
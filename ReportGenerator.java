import java.util.ArrayList;

public class ReportGenerator {

    public void generateStudentReport(String studentId, StudentManager sm, CourseManager cm, EnrollmentManager em) {
        System.out.println("\n=== Student Report ===");

        if (sm == null || cm == null || em == null) {
            System.out.println("Error: managers cannot be null.");
            return;
        }

        Student s = sm.findStudent(studentId);
        if (s == null) {
            System.out.println("Student not found: " + studentId);
            return;
        }

        System.out.println("Student info: " + s);

        ArrayList<Enrollment> enrolls = em.getEnrollmentsByStudent(studentId);
        if (enrolls.isEmpty()) {
            System.out.println("No enrollments.");
            System.out.println("GPA (from enrollments): 0.00");
            return;
        }

        System.out.printf("%-10s %-25s %-12s %-6s%n", "Course", "Course Name", "Semester", "Grade");
        System.out.println("--------------------------------------------------------------");

        for (Enrollment e : enrolls) {
            Course c = cm.findCourse(e.getCourseCode());
            String cname = (c == null) ? "(unknown)" : c.getCourseName();
            System.out.printf("%-10s %-25s %-12s %-6s%n",
                    safe(e.getCourseCode()),
                    safe(cname),
                    safe(e.getSemester()),
                    e.getGrade() == null ? "N/A" : e.getGrade()
            );
        }

        double gpa = em.calculateStudentGpa(studentId);
        System.out.printf("GPA (graded only): %.2f%n", gpa);
    }

    public void generateCourseReport(String courseCode, CourseManager cm, EnrollmentManager em) {
        System.out.println("\n=== Course Report ===");

        if (cm == null || em == null) {
            System.out.println("Error: managers cannot be null.");
            return;
        }

        Course c = cm.findCourse(courseCode);
        if (c == null) {
            System.out.println("Course not found: " + courseCode);
            return;
        }

        System.out.println("Course info: " + c);

        ArrayList<Enrollment> enrolls = em.getEnrollmentsByCourse(courseCode);
        if (enrolls.isEmpty()) {
            System.out.println("No enrollments for this course.");
            return;
        }

        System.out.printf("%-8s %-12s %-10s %-6s%n", "EnrollID", "StudentId", "Semester", "Grade");
        System.out.println("---------------------------------------------------");

        double sumPoints = 0.0;
        int gradedCount = 0;

        for (Enrollment e : enrolls) {
            System.out.printf("%-8s %-12s %-10s %-6s%n",
                    safe(e.getEnrollmentId()),
                    safe(e.getStudentId()),
                    safe(e.getSemester()),
                    e.getGrade() == null ? "N/A" : e.getGrade()
            );

            if (e.getGrade() != null) {
                sumPoints += e.getGradePoints();
                gradedCount++;
            }
        }

        double avg;

        if (gradedCount == 0) {
            avg = 0.0;
        } else {
            avg = sumPoints / gradedCount;
        }
        System.out.printf("Average grade points (graded only): %.2f%n", avg);
    }

    public void generateMajorReport(String major, StudentManager sm) {
        System.out.println("\n=== Major Report ===");

        if (sm == null) {
            System.out.println("Error: StudentManager cannot be null.");
            return;
        }

        ArrayList<Student> list = sm.getStudentsByMajor(major);
        if (list.isEmpty()) {
            System.out.println("No students found in major: " + major);
            return;
        }

        System.out.println("Major: " + major);
        System.out.printf("%-8s %-20s %-6s %-4s%n", "ID", "Name", "GPA", "Year");
        System.out.println("----------------------------------------------");

        double sum = 0.0;
        int count = 0;

        for (Student s : list) {
            System.out.printf("%-8s %-20s %-6.2f %-4d%n",
                    safe(s.getStudentId()),
                    safe(s.getFullName()),
                    s.getGpa(),
                    s.getYear()
            );
            sum += s.getGpa();
            count++;
        }

        double avg = (count == 0) ? 0.0 : sum / count;
        System.out.printf("Average GPA (Student.gpa field): %.2f%n", avg);
    }

    public void generateHonorRollReport(StudentManager sm, double minGpa) {
        System.out.println("\n=== Honor Roll Report ===");

        if (sm == null) {
            System.out.println("Error: StudentManager cannot be null.");
            return;
        }

        ArrayList<Student> honors = sm.getHonorStudents(minGpa);
        if (honors.isEmpty()) {
            System.out.println("No honor students with GPA >= " + minGpa);
            return;
        }

        System.out.println("Honor roll (min GPA = " + minGpa + ")");
        System.out.printf("%-8s %-20s %-6s %-18s%n", "ID", "Name", "GPA", "Major");
        System.out.println("-----------------------------------------------------");

        for (Student s : honors) {
            System.out.printf("%-8s %-20s %-6.2f %-18s%n",
                    safe(s.getStudentId()),
                    safe(s.getFullName()),
                    s.getGpa(),
                    safe(s.getMajor())
            );
        }
    }

    private String safe(String s) { return s == null ? "" : s; }
}
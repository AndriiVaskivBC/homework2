import java.util.ArrayList;

public class EnrollmentManager {
    private ArrayList<Enrollment> enrollments;
    private int idCounter = 1;

    public EnrollmentManager() {
        this.enrollments = new ArrayList<>();
    }

    private String nextId() {
        String id = String.format("E%04d", idCounter);
        idCounter++;
        return id;
    }

    // capacity check + duplicate check
    public void enrollStudent(String studentId, String courseCode, String semester, CourseManager courseManager) {
        if (isBlank(studentId) || isBlank(courseCode) || isBlank(semester)) {
            System.out.println("Error: studentId/courseCode/semester cannot be empty.");
            return;
        }
        if (courseManager == null) {
            System.out.println("Error: courseManager is null.");
            return;
        }

        Course course = courseManager.findCourse(courseCode);
        if (course == null) {
            System.out.println("Error: Course not found: " + courseCode);
            return;
        }

        if (getEnrollmentCount(courseCode) >= course.getMaxEnrollment()) {
            System.out.println("Error: Course at capacity: " + courseCode);
            return;
        }

        for (Enrollment e : enrollments) {
            if (e != null &&
                    studentId.equals(e.getStudentId()) &&
                    courseCode.equals(e.getCourseCode()) &&
                    semester.equalsIgnoreCase(e.getSemester())) {
                System.out.println("Error: Already enrolled in this course for this semester.");
                return;
            }
        }

        enrollments.add(new Enrollment(nextId(), studentId, courseCode, semester));
    }

    public boolean dropEnrollment(String enrollmentId) {
        Enrollment e = findEnrollment(enrollmentId);
        if (e == null) {
            return false;
        }
        return enrollments.remove(e);
    }

    public Enrollment findEnrollment(String enrollmentId) {
        if (isBlank(enrollmentId)) {
            return null;
        }
        for (Enrollment e : enrollments) {
            if (e != null && enrollmentId.equals(e.getEnrollmentId())) {
                return e;
            }
        }
        return null;
    }

    public ArrayList<Enrollment> getEnrollmentsByStudent(String studentId) {
        ArrayList<Enrollment> result = new ArrayList<>();
        if (isBlank(studentId)) {
            return result;
        }

        for (Enrollment e : enrollments) {
            if (e != null && studentId.equals(e.getStudentId())) {
                result.add(e);
            }
        }
        return result;
    }

    public ArrayList<Enrollment> getEnrollmentsByCourse(String courseCode) {
        ArrayList<Enrollment> result = new ArrayList<>();
        if (isBlank(courseCode)) {
            return result;
        }

        for (Enrollment e : enrollments) {
            if (e != null && courseCode.equals(e.getCourseCode())) {
                result.add(e);
            }
        }
        return result;
    }

    public void assignGrade(String enrollmentId, String grade) {
        Enrollment e = findEnrollment(enrollmentId);
        if (e == null) {
            System.out.println("Error: Enrollment not found: " + enrollmentId);
            return;
        }
        if (!isValidGrade(grade)) {
            System.out.println("Error: Invalid grade (A/B/C/D/F only).");
            return;
        }
        e.setGrade(grade.trim().toUpperCase());
    }

    public double calculateStudentGpa(String studentId) {
        ArrayList<Enrollment> list = getEnrollmentsByStudent(studentId);
        if (list.isEmpty()) {
            return 0.0;
        }

        double sum = 0.0;
        int count = 0;

        for (Enrollment e : list) {
            if (e == null) {
                continue;
            }
            if (e.getGrade() == null) {
                continue; 
            } // ignore ungraded
            sum += e.getGradePoints();
            count++;
        }
        return count == 0 ? 0.0 : sum / count;
    }

    public ArrayList<String> getStudentsInCourse(String courseCode) {
        ArrayList<String> result = new ArrayList<>();
        if (isBlank(courseCode)) {
            return result;
        }

        for (Enrollment e : enrollments) {
            if (e == null) {
                continue;
            }
            if (!courseCode.equals(e.getCourseCode())) {
                continue;
            }

            String sid = e.getStudentId();
            if (sid != null && !result.contains(sid)) {
                result.add(sid);
            }
        }
        return result;
    }

    public int getEnrollmentCount(String courseCode) {
        if (isBlank(courseCode)) {
            return 0;
        }
        int count = 0;
        for (Enrollment e : enrollments) {
            if (e != null && courseCode.equals(e.getCourseCode())) {
                count++;
            }
        }
        return count;
    }

    public void printAllEnrollments() {
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments.");
            return;
        }

        System.out.printf("%-8s %-10s %-10s %-12s %-6s%n",
                "EnrollID", "Student", "Course", "Semester", "Grade");
        System.out.println("--------------------------------------------------------------");

        for (Enrollment e : enrollments) {
            if (e == null) {
                continue;
            }
            System.out.printf("%-8s %-10s %-10s %-12s %-6s%n",
                    safe(e.getEnrollmentId()),
                    safe(e.getStudentId()),
                    safe(e.getCourseCode()),
                    safe(e.getSemester()),
                    e.getGrade() == null ? "N/A" : e.getGrade()
            );
        }
    }

    private boolean isValidGrade(String grade) {
        if (grade == null) {
            return false;
        }
        grade = grade.trim().toUpperCase();
        return grade.equals("A") || grade.equals("B") || grade.equals("C") || grade.equals("D") || grade.equals("F");
    }

    private boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }
    private String safe(String s) { return s == null ? "" : s; }
}
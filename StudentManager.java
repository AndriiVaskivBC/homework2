import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students;

    public StudentManager() {
        this.students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        if (student == null || student.getStudentId() == null || student.getStudentId().trim().isEmpty()) {
            System.out.println("Error: student/studentId is null or empty.");
            return;
        }

        if (findStudent(student.getStudentId()) != null) {
            System.out.println("Error: Duplicate studentId: " + student.getStudentId());
            return;
        }

        students.add(student);
    }

    public boolean removeStudent(String studentId) {
        Student s = findStudent(studentId);
        if (s == null) {
            return false;
        }
        return students.remove(s);
    }

    public Student findStudent(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            return null;
        }
        for (Student s : students) {
            if (s != null && studentId.equals(s.getStudentId())) {
                return s;
            }
        }
        return null;
    }

    public ArrayList<Student> getStudentsByMajor(String major) {
        ArrayList<Student> result = new ArrayList<>();
        if (major == null) {
            return result;
        }

        for (Student s : students) {
            if (s != null && major.equalsIgnoreCase(s.getMajor())) {
                result.add(s);
            }
        }
        return result;
    }

    public ArrayList<Student> getStudentsByYear(int year) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s != null && s.getYear() == year) {
                result.add(s);
            }
        }
        return result;
    }

    public ArrayList<Student> getHonorStudents(double minGpa) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s != null && s.getGpa() >= minGpa) {
                result.add(s);
            }
        }
        return result;
    }

    public double getAverageGpa() {
        if (students.isEmpty()) {
            return 0.0;
        }

        double sum = 0.0;
        int count = 0;

        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    public double getAverageGpaByMajor(String major) {
        if (major == null) {
            return 0.0;
        }

        double sum = 0.0;
        int count = 0;

        for (Student s : students) {
            if (s != null && major.equalsIgnoreCase(s.getMajor())) {
                sum += s.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    public void printAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students.");
            return;
        }

        System.out.printf("%-8s %-15s %-15s %-25s %-5s %-18s %-4s%n",
                "ID", "First", "Last", "Email", "GPA", "Major", "Year");
        System.out.println("----------------------------------------------------------------------------------------");

        for (Student s : students) {
            if (s == null) continue;
            System.out.printf("%-8s %-15s %-15s %-25s %-5.2f %-18s %-4d%n",
                    safe(s.getStudentId()),
                    safe(s.getFirstName()),
                    safe(s.getLastName()),
                    safe(s.getEmail()),
                    s.getGpa(),
                    safe(s.getMajor()),
                    s.getYear()
            );
        }
    }

    public int getTotalStudents() {
        return students.size();
    }

    public ArrayList<String> getAllMajors() {
        ArrayList<String> majors = new ArrayList<>();
        for (Student s : students) {
            if (s == null) {
                continue;
            }
            String m = s.getMajor();
            if (m == null || m.trim().isEmpty()) {
                continue;
            }

            boolean exists = false;
            for (String existing : majors) {
                if (existing.equalsIgnoreCase(m)) {
                    exists = true;
                    break;
                }
            }
            if (!exists) {
                majors.add(m);
            }
        }
        return majors;
    }

    private String safe(String s) { return s == null ? "" : s; }
}
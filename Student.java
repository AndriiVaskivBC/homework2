import java.util.Objects;

public class Student {
    private String studentId;
    private String firstName;
    private String lastName;
    private String email;
    private double gpa;     // 0..4
    private String major;
    private int year;       // 1..4

    public Student(String studentId, String firstName, String lastName, String email,
                   double gpa, String major, int year) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        setGpa(gpa);
        this.major = major;
        setYear(year);
    }

    public String getStudentId() { 
        return studentId; 
    }
    public void setStudentId(String studentId) { 
        this.studentId = studentId; 
    }

    public String getFirstName() { 
        return firstName; 
    }
    public void setFirstName(String firstName) { 
        this.firstName = firstName; 
    }

    public String getLastName() { 
        return lastName; 
    }
    public void setLastName(String lastName) { 
        this.lastName = lastName; 
    }

    public String getEmail() { 
        return email; 
    }
    public void setEmail(String email) { 
        this.email = email; 
    }

    public double getGpa() { 
        return gpa; 
    }
    public void setGpa(double gpa) {
        if (gpa < 0.0) {
            gpa = 0.0;
        }
        if (gpa > 4.0) {
            gpa = 4.0;
        }
        this.gpa = gpa;
    }

    public String getMajor() { return major; }
    public void setMajor(String major) { 
        this.major = major; 
    }

    public int getYear() { 
        return year; 
    }
    public void setYear(int year) {
        if (year < 1) {
            year = 1;
        }
        if (year > 4) {
            year = 4;
        }
        this.year = year;
    }

    public String getFullName() {
        String fn = (firstName == null) ? "" : firstName;
        String ln = (lastName == null) ? "" : lastName;
        return (fn + " " + ln).trim();
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", name='" + getFullName() + '\'' +
                ", email='" + email + '\'' +
                ", gpa=" + gpa +
                ", major='" + major + '\'' +
                ", year=" + year +
                '}';
    }

    // compare by studentId only
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Student)) {
            return false;
        }
        Student other = (Student) obj;
        return Objects.equals(this.studentId, other.studentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }
}
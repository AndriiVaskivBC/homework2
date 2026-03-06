import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystemMain {

    public static void main(String[] args) {
        StudentManager sm = new StudentManager();
        CourseManager cm = new CourseManager();
        EnrollmentManager em = new EnrollmentManager();
        ReportGenerator rg = new ReportGenerator();

        seedSampleData(sm, cm, em);

        // Small demos for generics requirements
        demoGenericUtilities();
        demoGenericDataStructures();
        demoPairUsage(sm, cm);

        runMenu(sm, cm, em, rg);
    }

    // =========================
    // MENU (6.1)
    // =========================
    private static void runMenu(StudentManager sm, CourseManager cm, EnrollmentManager em, ReportGenerator rg) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n==== Student Management System ====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Find Student");
            System.out.println("4. List All Students");
            System.out.println("5. Add Course");
            System.out.println("6. Enroll Student in Course");
            System.out.println("7. Assign Grade");
            System.out.println("8. Calculate Student GPA");
            System.out.println("9. Generate Reports");
            System.out.println("10. Exit");
            System.out.print("Choose: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    addStudentUI(sc, sm);
                    break;
                case "2":
                    removeStudentUI(sc, sm);
                    break;
                case "3":
                    findStudentUI(sc, sm);
                    break;
                case "4":
                    sm.printAllStudents();
                    break;
                case "5":
                    addCourseUI(sc, cm);
                    break;
                case "6":
                    enrollStudentUI(sc, sm, cm, em);
                    break;
                case "7":
                    assignGradeUI(sc, em);
                    break;
                case "8":
                    calculateGpaUI(sc, sm, em);
                    break;
                case "9":
                    reportsUI(sc, sm, cm, em, rg);
                    break;
                case "10":
                    System.out.println("Bye!");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // =========================
    // UI HELPERS
    // =========================
    private static void addStudentUI(Scanner sc, StudentManager sm) {
        System.out.print("studentId (e.g., S011): ");
        String id = sc.nextLine().trim();

        System.out.print("firstName: ");
        String fn = sc.nextLine().trim();

        System.out.print("lastName: ");
        String ln = sc.nextLine().trim();

        System.out.print("email: ");
        String email = sc.nextLine().trim();

        System.out.print("gpa (0.0-4.0): ");
        double gpa = parseDoubleSafe(sc.nextLine().trim());

        System.out.print("major: ");
        String major = sc.nextLine().trim();

        System.out.print("year (1-4): ");
        int year = parseIntSafe(sc.nextLine().trim());

        sm.addStudent(new Student(id, fn, ln, email, gpa, major, year));
    }

    private static void removeStudentUI(Scanner sc, StudentManager sm) {
        System.out.print("Student ID to remove: ");
        String id = sc.nextLine().trim();
        boolean removed = sm.removeStudent(id);
        System.out.println(removed ? "Removed." : "Student not found.");
    }

    private static void findStudentUI(Scanner sc, StudentManager sm) {
        System.out.print("Student ID to find: ");
        String id = sc.nextLine().trim();
        Student s = sm.findStudent(id);
        System.out.println(s == null ? "Not found." : s);
    }

    private static void addCourseUI(Scanner sc, CourseManager cm) {
        System.out.print("courseCode (e.g., CISC3130): ");
        String code = sc.nextLine().trim();

        System.out.print("courseName: ");
        String name = sc.nextLine().trim();

        System.out.print("credits: ");
        int credits = parseIntSafe(sc.nextLine().trim());

        System.out.print("instructor: ");
        String instr = sc.nextLine().trim();

        System.out.print("maxEnrollment: ");
        int max = parseIntSafe(sc.nextLine().trim());

        Course c = new Course(code, name, credits, instr, max);

        System.out.print("Add prerequisites? (y/n): ");
        String yn = sc.nextLine().trim();
        if (yn.equalsIgnoreCase("y")) {
            while (true) {
                System.out.print("Prereq course code (blank to stop): ");
                String p = sc.nextLine().trim();
                if (p.isEmpty()) break;
                c.addPrerequisite(p);
            }
        }

        cm.addCourse(c);
    }

    private static void enrollStudentUI(Scanner sc, StudentManager sm, CourseManager cm, EnrollmentManager em) {
        System.out.print("studentId: ");
        String sid = sc.nextLine().trim();
        if (sm.findStudent(sid) == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("courseCode: ");
        String code = sc.nextLine().trim();
        if (cm.findCourse(code) == null) {
            System.out.println("Course not found.");
            return;
        }

        System.out.print("semester (e.g., Fall 2024): ");
        String sem = sc.nextLine().trim();

        // capacity check happens inside EnrollmentManager using CourseManager
        em.enrollStudent(sid, code, sem, cm);
    }

    private static void assignGradeUI(Scanner sc, EnrollmentManager em) {
        em.printAllEnrollments();
        System.out.print("enrollmentId: ");
        String eid = sc.nextLine().trim();

        System.out.print("grade (A/B/C/D/F): ");
        String grade = sc.nextLine().trim();

        em.assignGrade(eid, grade);
    }

    private static void calculateGpaUI(Scanner sc, StudentManager sm, EnrollmentManager em) {
        System.out.print("studentId: ");
        String sid = sc.nextLine().trim();
        if (sm.findStudent(sid) == null) {
            System.out.println("Student not found.");
            return;
        }

        double gpa = em.calculateStudentGpa(sid);
        System.out.printf("GPA (graded enrollments only): %.2f%n", gpa);
    }

    private static void reportsUI(Scanner sc, StudentManager sm, CourseManager cm, EnrollmentManager em, ReportGenerator rg) {
        System.out.println("\nReports:");
        System.out.println("1) Student report");
        System.out.println("2) Course report");
        System.out.println("3) Major report");
        System.out.println("4) Honor roll report");
        System.out.print("Choose: ");
        String r = sc.nextLine().trim();

        switch (r) {
            case "1":
                System.out.print("studentId: ");
                rg.generateStudentReport(sc.nextLine().trim(), sm, cm, em);
                break;
            case "2":
                System.out.print("courseCode: ");
                rg.generateCourseReport(sc.nextLine().trim(), cm, em);
                break;
            case "3":
                System.out.print("major: ");
                rg.generateMajorReport(sc.nextLine().trim(), sm);
                break;
            case "4":
                System.out.print("minGpa: ");
                double min = parseDoubleSafe(sc.nextLine().trim());
                rg.generateHonorRollReport(sm, min);
                break;
            default:
                System.out.println("Invalid report option.");
        }
    }

    // =========================
    // SAMPLE DATA (6.1)
    // =========================
    private static void seedSampleData(StudentManager sm, CourseManager cm, EnrollmentManager em) {
        // 10 students
        sm.addStudent(new Student("S001", "John", "Smith", "john@school.edu", 3.2, "Computer Science", 2));
        sm.addStudent(new Student("S002", "Alice", "Brown", "alice@school.edu", 3.9, "Mathematics", 3));
        sm.addStudent(new Student("S003", "Bob", "Davis", "bob@school.edu", 2.7, "Computer Science", 1));
        sm.addStudent(new Student("S004", "Kate", "Wilson", "kate@school.edu", 3.5, "Physics", 4));
        sm.addStudent(new Student("S005", "Mike", "Adams", "mike@school.edu", 2.9, "Mathematics", 2));
        sm.addStudent(new Student("S006", "Nina", "Clark", "nina@school.edu", 3.7, "Computer Science", 3));
        sm.addStudent(new Student("S007", "Oleg", "Ivanov", "oleg@school.edu", 3.1, "Computer Science", 1));
        sm.addStudent(new Student("S008", "Sara", "King", "sara@school.edu", 3.8, "Physics", 2));
        sm.addStudent(new Student("S009", "Tom", "Lee", "tom@school.edu", 2.4, "Mathematics", 1));
        sm.addStudent(new Student("S010", "Liam", "Ng", "liam@school.edu", 3.0, "Computer Science", 4));

        // 5 courses
        Course c1 = new Course("CISC1115", "Intro Programming", 3, "Prof A", 50);
        Course c2 = new Course("CISC3115", "Data Structures", 3, "Prof B", 30);
        Course c3 = new Course("CISC3130", "Software Development", 3, "Prof B", 30);
        Course c4 = new Course("MATH1201", "Calculus I", 4, "Prof C", 40);
        Course c5 = new Course("MATH1202", "Calculus II", 4, "Prof C", 35);

        // prerequisites
        c2.addPrerequisite("CISC1115");
        c3.addPrerequisite("CISC3115");
        c5.addPrerequisite("MATH1201");

        cm.addCourse(c1);
        cm.addCourse(c2);
        cm.addCourse(c3);
        cm.addCourse(c4);
        cm.addCourse(c5);

        // enrollments (a bunch)
        em.enrollStudent("S001", "CISC1115", "Fall 2024", cm);
        em.enrollStudent("S001", "MATH1201", "Fall 2024", cm);

        em.enrollStudent("S002", "MATH1201", "Fall 2024", cm);
        em.enrollStudent("S002", "MATH1202", "Spring 2025", cm);

        em.enrollStudent("S003", "CISC1115", "Fall 2024", cm);
        em.enrollStudent("S004", "MATH1201", "Fall 2024", cm);

        em.enrollStudent("S006", "CISC1115", "Fall 2024", cm);
        em.enrollStudent("S006", "CISC3115", "Spring 2025", cm);
        em.enrollStudent("S006", "CISC3130", "Fall 2025", cm);

        em.enrollStudent("S007", "CISC1115", "Fall 2024", cm);
        em.enrollStudent("S007", "CISC3115", "Spring 2025", cm);

        em.enrollStudent("S008", "MATH1201", "Fall 2024", cm);
        em.enrollStudent("S010", "CISC1115", "Fall 2024", cm);

        // assign grades (we scan enrollments by course)
        for (Enrollment e : em.getEnrollmentsByCourse("CISC1115")) {
            String sid = e.getStudentId();
            if ("S001".equals(sid)) em.assignGrade(e.getEnrollmentId(), "A");
            else if ("S003".equals(sid)) em.assignGrade(e.getEnrollmentId(), "C");
            else if ("S006".equals(sid)) em.assignGrade(e.getEnrollmentId(), "A");
            else em.assignGrade(e.getEnrollmentId(), "B");
        }
        for (Enrollment e : em.getEnrollmentsByCourse("MATH1201")) {
            em.assignGrade(e.getEnrollmentId(), "B");
        }
        // leave some ungraded on purpose
    }

    // =========================
    // GENERICS DEMOS (4-5)
    // =========================
    private static void demoGenericUtilities() {
        System.out.println("\n=== Generics Utilities Demo ===");
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(5);
        nums.add(10);
        nums.add(20);

        System.out.println("sum(T extends Number) = " + GenericArrayListUtils.sum(nums));
        System.out.println("average(T extends Number) = " + GenericArrayListUtils.average(nums));
        System.out.println("sumNumbers(? extends Number) = " + GenericArrayListUtils.sumNumbers(nums));

        ArrayList<Integer> above10 = GenericArrayListUtils.filterAbove(nums, 10);
        System.out.println("filterAbove(10) = " + above10);

        ArrayList<Number> listSuper = new ArrayList<>();
        GenericArrayListUtils.addNumbers(listSuper);
        System.out.println("addNumbers(? super Integer) -> " + listSuper);

        System.out.println("printList(?)");
        GenericArrayListUtils.printList(nums);

        System.out.println("Wildcards explanation:");
        System.out.println("  ? extends Number -> READ only (good for sum), cannot add (except null)");
        System.out.println("  ? super Integer  -> WRITE Integers (good for add), reading is Object");
        System.out.println("  ?               -> any type, read as Object only (good for printing)");
    }

    private static void demoGenericDataStructures() {
        System.out.println("\n=== Stack/Queue Demo ===");

        GenericStack<String> stack = new GenericStack<>();
        stack.push("A");
        stack.push("B");
        stack.push("C");
        System.out.println("Stack peek=" + stack.peek() + ", pop=" + stack.pop() + ", now=" + stack);

        GenericQueue<Integer> queue = new GenericQueue<>();
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        System.out.println("Queue peek=" + queue.peek() + ", dequeue=" + queue.dequeue() + ", now=" + queue);
    }

    private static void demoPairUsage(StudentManager sm, CourseManager cm) {
        System.out.println("\n=== Pair Demo ===");

        ArrayList<Pair<String, Double>> courseGrades = new ArrayList<>();
        courseGrades.add(new Pair<>("CISC1115", 4.0));
        courseGrades.add(new Pair<>("MATH1201", 3.0));
        System.out.println("Course code + grade points: " + courseGrades);

        Student s = sm.findStudent("S001");
        Course c = cm.findCourse("CISC1115");

        ArrayList<Pair<Student, Course>> enrollmentPairs = new ArrayList<>();
        enrollmentPairs.add(new Pair<>(s, c));
        System.out.println("Enrollment (Student, Course) pairs: " + enrollmentPairs);
    }

    // =========================
    // PARSERS
    // =========================
    private static int parseIntSafe(String s) {
        try {
            return Integer.parseInt(s);
        } catch (Exception e) {
            return 0;
        }
    }

    private static double parseDoubleSafe(String s) {
        try {
            return Double.parseDouble(s);
        } catch (Exception e) {
            return 0.0;
        }
    }
}
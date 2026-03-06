Student Management System (Java)

Description
===================================================================================
This project is a simple student management system written in Java.
The goal of the project was to practice using ArrayLists, Generics,
and Object-Oriented Programming with multiple classes.

The system allows storing students, courses, and enrollments.
It can also calculate GPA and generate some basic reports.

===================================================================================
Classes

Student
This class represents a student. It stores information like student ID,
first name, last name, email, GPA, major, and year.

Course
This class represents a course. It stores the course code, course name,
credits, instructor name, and prerequisites.

Enrollment
This class represents the connection between a student and a course.
It stores the student ID, course code, semester, and grade.


Manager Classes

StudentManager
This class manages all students using an ArrayList. It allows adding,
removing, and searching students, as well as filtering them by major
or year.

CourseManager
This class manages all courses. It allows adding courses and searching
for courses by instructor.

EnrollmentManager
This class handles enrolling students into courses, dropping enrollments,
assigning grades, and calculating GPA.


Other Classes

ReportGenerator
This class generates simple reports like student report, course report,
major report, and honor roll.

ArrayListOperationsDemo
This class demonstrates different ArrayList operations such as converting
arrays to ArrayLists, sorting, searching, and using subList.

GenericList
A simple generic container class that uses an ArrayList internally.

GenericStack
A stack implementation using ArrayList and generics.

GenericQueue
A queue implementation using ArrayList and generics.

Pair
A generic class used to store two related values together.

===================================================================================
How to Compile

Open the terminal in the project folder and run:

javac *.java

===================================================================================
How to Run

Run the main program with:

java StudentManagementSystemMain

===================================================================================
Assumptions

Student IDs and course codes are unique.
Grades must be A, B, C, D, or F.
GPA is calculated only from enrollments that already have grades.

===================================================================================
Challenges

Some parts of the project were a bit challenging. For example,
designing how the classes should work together and making sure
the GPA calculation works correctly. It also took some time to
organize all the classes and methods.

===================================================================================
What I Learned

From this project I learned how to work with ArrayLists in different
situations, how generics work in Java, and how to organize a program
with multiple classes. I also practiced building small data structures
like stack and queue using ArrayList.
===================================================================================
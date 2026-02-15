/**
 * Represents a course with details such as course name, code,
 * student name, instructor, and credit hours.
 */
public class CS3331 {
    // ATTRIBUTES
    private String courseName;
    private int courseCode;
    private String studentName;
    private String instructor;
    private int creditHours;

    /**
     * Constructs a CS3331 course object.
     * 
     * @param courseName   the name of the course
     * @param courseCode   the unique code of the course
     * @param studentName  the name of the enrolled student
     * @param instructor   the name of the course instructor
     * @param creditHours  the number of credit hours for the course
     */
    public CS3331(String courseName, int courseCode, String studentName, String instructor, int creditHours) {
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.studentName = studentName;
        this.instructor = instructor;
        this.creditHours = creditHours;
    }

    /**
     * Sets the course name.
     * 
     * @param courseName the new course name
     */
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    /**
     * Sets the course code.
     * 
     * @param courseCode the new course code
     */
    public void setCourseCode(int courseCode) {
        this.courseCode = courseCode;
    }

    /**
     * Sets the student name.
     * 
     * @param studentName the new student name
     */
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    /**
     * Sets the instructor's name.
     * 
     * @param instructor the new instructor name
     */
    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    /**
     * Sets the credit hours.
     * 
     * @param creditHours the new credit hours
     */
    public void setCreditHours(int creditHours) {
        this.creditHours = creditHours;
    }

    /**
     * Retrieves the course name.
     * 
     * @return the course name
     */
    public String getCourseName() {
        return courseName;
    }

    /**
     * Retrieves the course code.
     * 
     * @return the course code
     */
    public int getCourseCode() {
        return courseCode;
    }

    /**
     * Retrieves the student name.
     * 
     * @return the student name
     */
    public String getStudentName() {
        return studentName;
    }

    /**
     * Retrieves the instructor's name.
     * 
     * @return the instructor's name
     */
    public String getInstructor() {
        return instructor;
    }

    /**
     * Retrieves the credit hours.
     * 
     * @return the credit hours
     */
    public int getCreditHours() {
        return creditHours;
    }

    /**
     * Prints the course information to the console.
     */
    public void printCourseInfo() {
        System.out.println("Course Name: " + courseName + "(" + courseCode + ")");
        System.out.println("Student Name: " + studentName);
        System.out.println("Instructor: " + instructor);
        System.out.println("Credit hours for this course: " + creditHours);
    }

    /**
     * Main method to create a CS3331 course object and display its details.
     * 
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        CS3331 cs3331 = new CS3331("Advanced Object Oriented Programming", 23430, "Jorge", "Mr.Gurijala", 3);
        cs3331.printCourseInfo();
    }
}


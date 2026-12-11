`src/Course.java`
```java
public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int arraySize) {
        if (courseName == null || courseName.isBlank()) {
            throw new IllegalArgumentException("Course name cannot be empty.");
        }
        if (instructor == null || instructor.isBlank()) {
            throw new IllegalArgumentException("Instructor name cannot be empty.");
        }
        if (arraySize <= 0) {
            throw new IllegalArgumentException("Course capacity must be greater than 0.");
        }
        this.courseName = courseName.trim();
        this.instructor = instructor.trim();
        this.students = new Student[arraySize];
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        if (courseName == null || courseName.isBlank()) {
            throw new IllegalArgumentException("Course name cannot be empty.");
        }
        this.courseName = courseName.trim();
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        if (instructor == null || instructor.isBlank()) {
            throw new IllegalArgumentException("Instructor name cannot be empty.");
        }
        this.instructor = instructor.trim();
    }

    public Student[] getStudents() {
        return students;
    }

    public boolean addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Cannot add a null student.");
            return false;
        }
        if (index < 0 || index >= students.length) {
            System.out.println("Invalid index " + index + " for course roster.");
            return false;
        }
        students[index] = s;
        return true;
    }

    public double courseAverageGPA() {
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

    public Student highestCreditStudent() {
        Student top = null;
        for (Student s : students) {
            if (s != null && (top == null || s.getCredits() > top.getCredits())) {
                top = s;
            }
        }
        return top;
    }

    @Override
    public String toString() {
        int enrolled = 0;
        for (Student s : students) {
            if (s != null) {
                enrolled++;
            }
        }
        return String.format(
            "Course{name='%s', instructor='%s', enrolled=%d/%d, avgGPA=%.2f}",
            courseName, instructor, enrolled, students.length, courseAverageGPA()
        );
    }
}
```[cite: 1, 2]

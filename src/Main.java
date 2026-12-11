`src/Main.java`
```java
public class Main {
    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }
        Student top = null;
        for (Student s : arr) {
            if (s != null && (top == null || s.getGpa() > top.getGpa())) {
                top = s;
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int total = 0;
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Student s1 = new Student("Aruzhan Serik", "S101", "Computer Science");
        Student s2 = new Student("Daniyar Kim", "S102", "Information Systems");
        Student s3 = new Student("Madina Omar", "S103", "Software Engineering");
        Student s4 = new Student("Timur Akhmetov", "S104", "Data Science");
        Student s5 = new Student("Sofiya Lee", "S105", "Cybersecurity");

        s1.updateGPA(3.85);
        s1.addCredits(60);

        s2.updateGPA(3.40);
        s2.addCredits(75);

        s3.updateGPA(3.92);
        s3.addCredits(45);

        s4.updateGPA(2.95);
        s4.addCredits(90);

        s5.updateGPA(3.60);
        s5.addCredits(30);

        Student[] allStudents = {s1, s2, s3, s4, s5};

        System.out.println("=== All Students ===");
        for (Student s : allStudents) {
            System.out.println(s);
        }

        System.out.println("\n=== Array Statistics ===");
        System.out.println("Top GPA Student: " + getTopStudent(allStudents));
        System.out.println("Honors Students Count: " + countHonors(allStudents));
        System.out.println("Total Credits Earned: " + totalCredits(allStudents));

        Course oopCourse = new Course("Object-Oriented Programming", "Dr. K. Nurlan", 4);
        oopCourse.addStudent(s1, 0);
        oopCourse.addStudent(s2, 1);
        oopCourse.addStudent(s3, 2);
        oopCourse.addStudent(s4, 3);

        System.out.println("\n=== Course Summary ===");
        System.out.println(oopCourse);
        System.out.printf("Course Average GPA: %.2f%n", oopCourse.courseAverageGPA());
        System.out.println("Highest Credit Student in Course: " + oopCourse.highestCreditStudent());
    }
}
```[cite: 2]

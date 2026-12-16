package src;
public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int arraySize) {
        this.courseName = courseName;
        this.instructor = instructor;

        if (arraySize > 0) {
            students = new Student[arraySize];
        } else {
            students = new Student[1];
            System.out.println("Array size must be positive. Size 1 was used.");
        }
    }

    public void addStudent(Student s, int index) {
        if (index >= 0 && index < students.length) {
            students[index] = s;
        } else {
            System.out.println("Invalid student index: " + index);
        }
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                sum += students[i].getGpa();
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }

        return sum / count;
    }

    public Student highestCreditStudent() {
        Student bestStudent = null;

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                if (bestStudent == null
                        || students[i].getCredits() > bestStudent.getCredits()) {
                    bestStudent = students[i];
                }
            }
        }

        return bestStudent;
    }

    @Override
    public String toString() {
        int count = 0;

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                count++;
            }
        }

        return "Course: " + courseName
                + "\nInstructor: " + instructor
                + "\nStudents enrolled: " + count;
    }
}

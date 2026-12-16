package src;
public class Main {
    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }

        Student topStudent = null;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (topStudent == null
                        || arr[i].getGpa() > topStudent.getGpa()) {
                    topStudent = arr[i];
                }
            }
        }

        return topStudent;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }

        return count;
    }

    public static int totalCredits(Student[] arr) {
        int total = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                total += arr[i].getCredits();
            }
        }

        return total;
    }

    public static void main(String[] args) {
        Student[] students = new Student[5];

        students[0] = new Student("Aruzhan", "S001", "Computer Science");
        students[1] = new Student("Dias", "S002", "Information Systems");
        students[2] = new Student("Amina", "S003", "Software Engineering");
        students[3] = new Student("Nurlan", "S004", "Computer Science");
        students[4] = new Student("Madina", "S005", "Cybersecurity");

        students[0].updateGPA(3.8);
        students[1].updateGPA(3.2);
        students[2].updateGPA(3.9);
        students[3].updateGPA(2.9);
        students[4].updateGPA(3.5);

        students[0].addCredits(60);
        students[1].addCredits(45);
        students[2].addCredits(75);
        students[3].addCredits(30);
        students[4].addCredits(55);

        System.out.println("=== STUDENT DETAILS ===");
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }

        Course course = new Course("Object-Oriented Programming", "Mr. Smith", 5);

        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("\n=== COURSE INFORMATION ===");
        System.out.println(course);
        System.out.printf("Average GPA: %.2f%n", course.courseAverageGPA());

        Student highestCredit = course.highestCreditStudent();
        if (highestCredit != null) {
            System.out.println("Highest-credit student: " + highestCredit.getName()
                    + " (" + highestCredit.getCredits() + " credits)");
        }

        System.out.println("\n=== ARRAY PROCESSING ===");
        Student topStudent = getTopStudent(students);
        if (topStudent != null) {
            System.out.println("Highest GPA student: " + topStudent.getName()
                    + " (" + topStudent.getGpa() + ")");
        }

        System.out.println("Number of honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }
}

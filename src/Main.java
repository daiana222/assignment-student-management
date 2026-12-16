public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Sarina Daiana", "ST301", "Computer Science");
        Student s2 = new Student("Amina Maratova", "ST302", "Software Engineering");
        Student s3 = new Student("Daulet Armanov", "ST303", "Data Science");
        Student s4 = new Student("Madina Kanatova", "ST304", "Information Systems");
        Student s5 = new Student("Alisher Nurlanov", "ST305", "Cybersecurity");

        s1.updateGPA(3.85);
        s1.addCredits(64);

        s2.updateGPA(3.25);
        s2.addCredits(50);

        s3.updateGPA(3.70);
        s3.addCredits(72);

        s4.updateGPA(2.90);
        s4.addCredits(42);

        s5.updateGPA(3.55);
        s5.addCredits(58);

        Student[] students = { s1, s2, s3, s4, s5 };

        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }

        Course course = new Course("Object-Oriented Programming", "Dr. A. Suleimenov", 5);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println(course);
        for (int i = 0; i < course.getStudents().length; i++) {
            if (course.getStudents()[i] != null) {
                System.out.println("[" + i + "] " + course.getStudents()[i].getName());
            }
        }

        Student maxCredit = course.highestCreditStudent();
        System.out.println("Highest-credit student: " + maxCredit.getName());
        System.out.printf("Course average GPA: %.2f%n", course.courseAverageGPA());

        System.out.println("\n=== Error handling demo ===");
        course.addStudent(s1, 10);
        course.addStudent(null, 0);

        System.out.println("\n=== Array processing ===");
        Student top = getTopStudent(students);
        System.out.println("Top GPA student: " + top.getName() + " (GPA: " + top.getGpa() + ")");
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        Student best = null;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (best == null || arr[i].getGpa() > best.getGpa()) {
                    best = arr[i];
                }
            }
        }
        return best;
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
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                sum += arr[i].getCredits();
            }
        }
        return sum;
    }
}

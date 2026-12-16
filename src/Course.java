public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public Student[] getStudents() {
        return students;
    }

    public void addStudent(Student s, int index) {
        if (index < 0 || index >= students.length) {
            System.out.println("Error: index " + index + " is out of range.");
            return;
        }
        if (s == null) {
            System.out.println("Error: student is null.");
            return;
        }
        students[index] = s;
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
        Student maxStudent = null;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                if (maxStudent == null || students[i].getCredits() > maxStudent.getCredits()) {
                    maxStudent = students[i];
                }
            }
        }
        return maxStudent;
    }

    @Override
    public String toString() {
        int count = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                count++;
            }
        }
        return "Course{courseName='" + courseName + "', instructor='" + instructor +
               "', enrolled=" + count + "/" + students.length + "}";
    }
}

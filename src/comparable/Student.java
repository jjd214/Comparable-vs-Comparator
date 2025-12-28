package comparable;

public class Student implements Comparable<Student> {

    public String name;
    public double grade;

    public Student () {}
    public Student (String name, double grade) {
        this.name = name;
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", grade=" + grade +
                '}';
    }

    @Override
    public int compareTo(Student student) {
        if (this.grade == student.grade) {
            return 0;
        } else if (this.grade > student.grade) {
            return 1;
        } else {
            return -1;
        }
    }
}

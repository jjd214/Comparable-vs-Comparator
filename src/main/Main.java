package main;

import comparable.Student;

import java.util.*;

public class Main {

    public static void main (String[] args) {

        Comparator<Student> comparator = new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                if (o1.grade == o2.grade) {
                    return 0;
                } else if (o1.grade > o2.grade) {
                    return 1;
                } else {
                    return -1;
                }
            }
        };

        Comparator<Student> comparator1 = (Student o1, Student o2) -> (o1.grade > o2.grade ? 1 : -1);


        ArrayList<Student> studentArrayList = new ArrayList<>();
        studentArrayList.add(new Student("Jacob", 2.75));
        studentArrayList.add(new Student("Johna", 2.25));
        studentArrayList.add(new Student("Jancis", 1.25));
        studentArrayList.add(new Student("Alex", 1.75));


        Collections.sort(studentArrayList, comparator1);

        for (Student student : studentArrayList) {
            System.out.println(student);
        }
    }
}

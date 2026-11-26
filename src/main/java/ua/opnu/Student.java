package ua.opnu;

import java.util.Arrays;

public class Student {

    private final String surname;
    private final String name;
    private final String group;
    private final int[] marks;

    public Student(String surname, String name, String group, int[] marks) {
        this.surname = surname;
        this.name = name;
        this.group = group;
        this.marks = marks.clone();
    }

    public String getSurname() {
        return surname;
    }

    public String getName() {
        return name;
    }

    public String getGroup() {
        return group;
    }

    public int[] getMarks() {
        return marks.clone();
    }

    @Override
    public String toString() {
        return surname + " " + name + " (" + group + ") " + Arrays.toString(marks);
    }
}

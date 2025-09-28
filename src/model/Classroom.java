package model;

import java.util.*;

public class Classroom {
    private final String name;
    private final Map<String, Student> students;
    private final Set<Assignment> assignments;

    public Classroom(String name) {
        this.name = name;
        this.students = new HashMap<>();
        this.assignments = new HashSet<>();
    }

    public String getName() {
        return name;
    }

    public boolean addStudent(Student student) {
        if (students.containsKey(student.getId())) {
            return false;
        }
        students.put(student.getId(), student);
        return true;
    }

    public Collection<Student> getStudents() {
        return Collections.unmodifiableCollection(students.values());
    }

    public boolean addAssignment(Assignment assignment) {
        return assignments.add(assignment);
    }

    public boolean hasAssignment(Assignment assignment) {
        return assignments.contains(assignment);
    }

    public Set<Assignment> getAssignments() {
        return Collections.unmodifiableSet(assignments);
    }

    public boolean hasStudent(String studentId) {
        return students.containsKey(studentId);
    }

    @Override
    public String toString() {
        return "Classroom{" +
                "name='" + name + '\'' +
                ", students=" + students.keySet() +
                ", assignments=" + assignments +
                '}';
    }
}
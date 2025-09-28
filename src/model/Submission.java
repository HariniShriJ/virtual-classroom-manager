package model;

import java.util.Objects;

public class Submission {
    private final Student student;
    private final Classroom classroom;
    private final Assignment assignment;

    public Submission(Student student, Classroom classroom, Assignment assignment) {
        this.student = student;
        this.classroom = classroom;
        this.assignment = assignment;
    }

    public Student getStudent() {
        return student;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public Assignment getAssignment() {
        return assignment;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Submission)) return false;
        Submission that = (Submission) o;
        return student.equals(that.student) &&
                classroom.equals(that.classroom) &&
                assignment.equals(that.assignment);
    }

    @Override
    public int hashCode() {
        return Objects.hash(student, classroom, assignment);
    }
}
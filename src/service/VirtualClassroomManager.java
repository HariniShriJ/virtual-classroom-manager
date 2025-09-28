package service;

import model.*;

import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class VirtualClassroomManager {
    private static final Logger LOGGER = Logger.getLogger(VirtualClassroomManager.class.getName());

    private final Map<String, Classroom> classrooms;
    private final Map<String, Student> students;
    private final Set<Submission> submissions;

    public VirtualClassroomManager() {
        classrooms = new HashMap<>();
        students = new HashMap<>();
        submissions = new HashSet<>();
    }

    // Classroom management
    public void addClassroom(String className) throws IllegalArgumentException {
        validateName(className);
        if (classrooms.containsKey(className)) {
            throw new IllegalArgumentException("Classroom already exists: " + className);
        }
        classrooms.put(className, new Classroom(className));
        LOGGER.info("Classroom " + className + " created.");
        System.out.println("Classroom " + className + " has been created.");
    }

    public void listClassrooms() {
        if (classrooms.isEmpty()) {
            System.out.println("No classrooms available.");
            return;
        }
        System.out.println("Classrooms:");
        classrooms.keySet().forEach(System.out::println);
    }

    public void removeClassroom(String className) throws IllegalArgumentException {
        validateName(className);
        if (!classrooms.containsKey(className)) {
            throw new IllegalArgumentException("Classroom does not exist: " + className);
        }
        classrooms.remove(className);
        LOGGER.info("Classroom " + className + " removed.");
        System.out.println("Classroom " + className + " has been removed.");
    }

    // Student management
    public void addStudent(String studentId, String className) throws IllegalArgumentException {
        validateId(studentId);
        validateName(className);

        Classroom classroom = classrooms.get(className);
        if (classroom == null) {
            throw new IllegalArgumentException("Classroom does not exist: " + className);
        }

        Student student = students.computeIfAbsent(studentId, Student::new);

        boolean added = classroom.addStudent(student);
        if (!added) {
            throw new IllegalArgumentException("Student " + studentId + " already enrolled in " + className);
        }
        LOGGER.info("Student " + studentId + " enrolled in " + className);
        System.out.println("Student " + studentId + " has been enrolled in " + className + ".");
    }

    public void listStudents(String className) throws IllegalArgumentException {
        validateName(className);
        Classroom classroom = classrooms.get(className);
        if (classroom == null) {
            throw new IllegalArgumentException("Classroom does not exist: " + className);
        }
        Collection<Student> classroomStudents = classroom.getStudents();
        if (classroomStudents.isEmpty()) {
            System.out.println("No students enrolled in " + className);
            return;
        }
        System.out.println("Students in " + className + ":");
        classroomStudents.stream()
                .map(Student::getId)
                .forEach(System.out::println);
    }

    // Assignment management
    public void scheduleAssignment(String className, String assignmentDetails) throws IllegalArgumentException {
        validateName(className);
        validateDetails(assignmentDetails);

        Classroom classroom = classrooms.get(className);
        if (classroom == null) {
            throw new IllegalArgumentException("Classroom does not exist: " + className);
        }

        Assignment assignment = new Assignment(assignmentDetails);
        boolean added = classroom.addAssignment(assignment);

        if (!added) {
            throw new IllegalArgumentException("Assignment already scheduled for " + className);
        }
        LOGGER.info("Assignment scheduled for " + className);
        System.out.println("Assignment for " + className + " has been scheduled.");
    }

    public void submitAssignment(String studentId, String className, String assignmentDetails) throws IllegalArgumentException {
        validateId(studentId);
        validateName(className);
        validateDetails(assignmentDetails);

        Classroom classroom = classrooms.get(className);
        if (classroom == null) {
            throw new IllegalArgumentException("Classroom does not exist: " + className);
        }

        Student student = students.get(studentId);
        if (student == null) {
            throw new IllegalArgumentException("Student does not exist: " + studentId);
        }

        if (!classroom.hasStudent(studentId)) {
            throw new IllegalArgumentException("Student " + studentId + " is not enrolled in " + className);
        }

        Assignment assignment = new Assignment(assignmentDetails);
        if (!classroom.hasAssignment(assignment)) {
            throw new IllegalArgumentException("Assignment not scheduled for " + className);
        }

        Submission submission = new Submission(student, classroom, assignment);
        if (submissions.contains(submission)) {
            throw new IllegalArgumentException("Assignment already submitted by Student " + studentId + " in " + className);
        }
        submissions.add(submission);
        LOGGER.info("Assignment submitted by Student " + studentId + " in " + className);
        System.out.println("Assignment submitted by Student " + studentId + " in " + className + ".");
    }

    // Validation helpers
    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name must not be empty");
        }
    }

    private void validateId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID must not be empty");
        }
    }

    private void validateDetails(String details) {
        if (details == null || details.trim().isEmpty()) {
            throw new IllegalArgumentException("Details must not be empty");
        }
    }
}
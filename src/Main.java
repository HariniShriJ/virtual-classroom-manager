import service.VirtualClassroomManager;
import util.InputHandler;

import java.util.logging.*;

public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    static {
        setupLogger();
    }

    private static void setupLogger() {
        Logger rootLogger = Logger.getLogger("");
        Handler consoleHandler = new ConsoleHandler();
        consoleHandler.setLevel(Level.INFO);
        rootLogger.setLevel(Level.INFO);
        rootLogger.addHandler(consoleHandler);
    }

    public static void main(String[] args) {
        VirtualClassroomManager manager = new VirtualClassroomManager();
        InputHandler inputHandler = new InputHandler();

        System.out.println("Welcome to the Virtual Classroom Manager.");
        System.out.println("Available commands:");
        System.out.println("add_classroom [class_name]");
        System.out.println("add_student [student_id] [class_name]");
        System.out.println("schedule_assignment [class_name] [assignment_details]");
        System.out.println("submit_assignment [student_id] [class_name] [assignment_details]");
        System.out.println("list_classrooms");
        System.out.println("list_students [class_name]");
        System.out.println("remove_classroom [class_name]");
        System.out.println("exit");

        boolean running = true;

        while (running) {
            String input = inputHandler.readCommand();
            if (input == null || input.isEmpty()) {
                continue;
            }
            String[] tokens = input.split("\\s+", 2);
            String command = tokens[0].toLowerCase();

            try {
                switch (command) {
                    case "add_classroom":
                        if (tokens.length < 2) {
                            System.out.println("Usage: add_classroom [class_name]");
                            break;
                        }
                        manager.addClassroom(tokens[1]);
                        break;

                    case "add_student":
                        if (tokens.length < 2) {
                            System.out.println("Usage: add_student [student_id] [class_name]");
                            break;
                        }
                        String[] studentParams = tokens[1].split("\\s+", 2);
                        if (studentParams.length < 2) {
                            System.out.println("Usage: add_student [student_id] [class_name]");
                            break;
                        }
                        manager.addStudent(studentParams[0], studentParams[1]);
                        break;

                    case "schedule_assignment":
                        if (tokens.length < 2) {
                            System.out.println("Usage: schedule_assignment [class_name] [assignment_details]");
                            break;
                        }
                        String[] assignmentParams = tokens[1].split("\\s+", 2);
                        if (assignmentParams.length < 2) {
                            System.out.println("Usage: schedule_assignment [class_name] [assignment_details]");
                            break;
                        }
                        manager.scheduleAssignment(assignmentParams[0], assignmentParams[1]);
                        break;

                    case "submit_assignment":
                        if (tokens.length < 2) {
                            System.out.println("Usage: submit_assignment [student_id] [class_name] [assignment_details]");
                            break;
                        }
                        String[] submitParams = tokens[1].split("\\s+", 3);
                        if (submitParams.length < 3) {
                            System.out.println("Usage: submit_assignment [student_id] [class_name] [assignment_details]");
                            break;
                        }
                        manager.submitAssignment(submitParams[0], submitParams[1], submitParams[2]);
                        break;

                    case "list_classrooms":
                        manager.listClassrooms();
                        break;

                    case "list_students":
                        if (tokens.length < 2) {
                            System.out.println("Usage: list_students [class_name]");
                            break;
                        }
                        manager.listStudents(tokens[1]);
                        break;

                    case "remove_classroom":
                        if (tokens.length < 2) {
                            System.out.println("Usage: remove_classroom [class_name]");
                            break;
                        }
                        manager.removeClassroom(tokens[1]);
                        break;

                    case "exit":
                        running = false;
                        System.out.println("Exiting Virtual Classroom Manager. Goodbye!");
                        break;

                    default:
                        System.out.println("Unknown command: " + command);
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
                LOGGER.log(Level.WARNING, "Invalid input or operation", e);
            } catch (Exception e) {
                System.out.println("An unexpected error occurred. Please try again.");
                LOGGER.log(Level.SEVERE, "Unexpected error", e);
            }
        }

        inputHandler.close();
    }
}
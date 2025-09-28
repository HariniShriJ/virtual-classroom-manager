# Virtual Classroom Manager

A terminal-based Java application to manage virtual classrooms, students, assignments, and submissions.

## Features

- Add, list, and remove virtual classrooms.
- Enroll students into classrooms and list students.
- Schedule assignments for classrooms.
- Submit assignments by students.
- Robust logging and exception handling.
- Input validation and defensive programming.

## How to Run

1. Compile all `.java` files under `src/` folder preserving package structure.
2. Run the `Main` class.
3. Use commands in the terminal as instructed.

## Available Commands

- `add_classroom [class_name]`
- `add_student [student_id] [class_name]`
- `schedule_assignment [class_name] [assignment_details]`
- `submit_assignment [student_id] [class_name] [assignment_details]`
- `list_classrooms`
- `list_students [class_name]`
- `remove_classroom [class_name]`
- `exit`

## Logging

Uses `java.util.logging` to log important events and errors.

## Notes

- Ensure Java 8 or above is installed.
- No external dependencies.

---

Feel free to fork or clone this project.
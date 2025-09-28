package util;

import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class InputHandler {
    private static final Logger LOGGER = Logger.getLogger(InputHandler.class.getName());

    private final Scanner scanner;

    public InputHandler() {
        scanner = new Scanner(System.in);
    }

    /**
     * Reads the next command line input from user.
     * @return the raw input line.
     */
    public String readCommand() {
        System.out.print("> ");
        String input = null;
        try {
            input = scanner.nextLine().trim();
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error reading user input", e);
        }
        return input;
    }

    public void close() {
        try {
            scanner.close();
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Error closing scanner", e);
        }
    }
}
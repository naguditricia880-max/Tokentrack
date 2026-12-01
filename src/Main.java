import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final HelpDeskQueue queue = new HelpDeskQueue();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    registerPerson();
                    break;
                case 2:
                    displayWaitingQueue();
                    break;
                case 3:
                    checkPosition();
                    break;
                case 4:
                    callNextToken();
                    break;
                case 5:
                    serveCurrentToken();
                    break;
                case 6:
                    skipCurrentToken();
                    break;
                case 7:
                    searchToken();
                    break;
                case 8:
                    displayStatistics();
                    break;
                case 9:
                    running = false;
                    System.out.println("Goodbye.");
                    break;
                default:
                    System.out.println("Invalid option. Choose from 1 to 9.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== TokenTrack Menu ===");
        System.out.println("1. Register a person and assign token");
        System.out.println("2. Display waiting queue");
        System.out.println("3. Check token position");
        System.out.println("4. Call next token");
        System.out.println("5. Mark current token as served");
        System.out.println("6. Skip current token");
        System.out.println("7. Search token");
        System.out.println("8. Display queue statistics");
        System.out.println("9. Exit");
    }

    private static void registerPerson() {
        try {
            System.out.print("Person name: ");
            String name = scanner.nextLine().trim();
            System.out.print("Service description: ");
            String service = scanner.nextLine().trim();
            System.out.print("Category (General/Technical/Academic): ");
            String category = scanner.nextLine().trim();

            QueueToken token = queue.assignToken(name, service, category);
            System.out.println("Registered: " + token);
        } catch (IllegalArgumentException exception) {
            System.out.println("Registration error: " + exception.getMessage());
        }
    }

    private static void displayWaitingQueue() {
        ArrayList<QueueToken> waiting = queue.getWaitingQueue();
        if (waiting.isEmpty()) {
            System.out.println("The waiting queue is empty.");
            return;
        }

        System.out.println("Waiting queue:");
        int position = 1;
        for (QueueToken token : waiting) {
            System.out.println(position + ". " + token
                    + " | " + token.getTokenCategory());
            position++;
        }
    }

    private static void checkPosition() {
        try {
            int tokenNumber = readInt("Enter token number: ");
            int position = queue.getPosition(tokenNumber);
            if (position == -1) {
                System.out.println("Token #" + tokenNumber
                        + " is not currently in the waiting queue.");
            } else {
                System.out.println("Token #" + tokenNumber
                        + " is at position " + position + ".");
            }
        } catch (IllegalArgumentException exception) {
            System.out.println("Position error: " + exception.getMessage());
        }
    }

    private static void callNextToken() {
        try {
            QueueToken token = queue.callNextToken();
            System.out.println("Calling: " + token
                    + " | " + token.getTokenCategory());
        } catch (IllegalStateException exception) {
            System.out.println("Call error: " + exception.getMessage());
        }
    }

    private static void serveCurrentToken() {
        try {
            QueueToken current = queue.getCurrentToken();
            queue.markCurrentTokenServed();
            System.out.println("Served: " + current);
        } catch (IllegalStateException exception) {
            System.out.println("Serve error: " + exception.getMessage());
        }
    }

    private static void skipCurrentToken() {
        try {
            QueueToken current = queue.getCurrentToken();
            queue.skipCurrentToken();
            System.out.println("Skipped: " + current);
        } catch (IllegalStateException exception) {
            System.out.println("Skip error: " + exception.getMessage());
        }
    }

    private static void searchToken() {
        try {
            int tokenNumber = readInt("Enter token number: ");
            QueueToken token = queue.findToken(tokenNumber);
            if (token == null) {
                System.out.println("Token #" + tokenNumber + " was not found.");
            } else {
                System.out.println(token
                        + " | " + token.getTokenCategory());
            }
        } catch (IllegalArgumentException exception) {
            System.out.println("Search error: " + exception.getMessage());
        }
    }

    private static void displayStatistics() {
        System.out.println("Waiting people: " + queue.getWaitingCount());
        QueueToken current = queue.getCurrentToken();
        if (current == null) {
            System.out.println("Current token: None");
        } else {
            System.out.println("Current token: " + current);
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Invalid number. Please enter a whole number.");
            }
        }
    }
}

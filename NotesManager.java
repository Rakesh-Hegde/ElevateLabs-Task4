import java.io.*;
import java.util.Scanner;

public class NotesManager {

    private static final String FILE_NAME = "notes.txt"; 
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        System.out.println("===== Welcome to Notes Manager =====");

        do {
            System.out.println("\n1. Write a Note");
            System.out.println("2. Read Notes");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    writeNote(scanner);
                    break;
                case 2:
                    readNotes();
                    break;
                case 3:
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 3);

        scanner.close();
    }

  
    private static void writeNote(Scanner scanner) {
        try {
            FileWriter fw = new FileWriter(FILE_NAME, true); 
            System.out.print("Enter your note: ");
            String note = scanner.nextLine();
            fw.write(note + "\n");
            fw.close();
            System.out.println("Note saved successfully!");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    private static void readNotes() {
        try {
            File file = new File(FILE_NAME);

            
            if (!file.exists()) {
                System.out.println("No notes found!");
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            System.out.println("\n===== Your Notes =====");
            while ((line = br.readLine()) != null) {
                System.out.println("- " + line);
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}

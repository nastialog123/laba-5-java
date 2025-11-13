import java.io.*;
import java.net.URL;
import java.util.*;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final FileManager fileManager = new FileManager();
    private static final List<Product> products = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("""
                    \n===== MENU =====
                    1. Find line with the most words (from file)
                    2. Work with objects (save/read/search)
                    3. Encrypt / Decrypt text file
                    4. Count HTML tags from URL
                    0. Exit
                    """);
            System.out.print("Choose: ");
            String option = scanner.nextLine().trim();

            try {
                switch (option) {
                    case "1" -> taskFindLongestLine();
                    case "2" -> taskObjectsMenu();
                    case "3" -> taskEncryptMenu();
                    case "4" -> taskTagCount();
                    case "0" -> { System.out.println("Bye!"); return; }
                    default -> System.out.println("Unknown command!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // ---- 1 ----
    private static void taskFindLongestLine() {
        System.out.print("Enter file path: ");
        String path = scanner.nextLine();

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line, maxLine = "";
            int maxCount = 0;
            while ((line = reader.readLine()) != null) {
                int count = line.trim().split("\\s+").length;
                if (count > maxCount) {
                    maxCount = count;
                    maxLine = line;
                }
            }
            System.out.println("\nLine with most words:");
            System.out.println(maxLine);
            System.out.println("(words: " + maxCount + ")");
        } catch (IOException e) {
            System.out.println("Cannot read file: " + e.getMessage());
        }
    }

    // ----- 2 ----
    private static void taskObjectsMenu() {
        while (true) {
            System.out.println("""
                    \n--- Objects Menu ---
                    1. Add product
                    2. Show all
                    3. Search by name
                    4. Save to file
                    5. Load from file
                    0. Back
                    """);
            System.out.print("Choose: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> addProduct();
                case "2" -> products.forEach(System.out::println);
                case "3" -> searchProduct();
                case "4" -> saveProducts();
                case "5" -> loadProducts();
                case "0" -> { return; }
                default -> System.out.println("Invalid option!");
            }
        }
    }

    private static void addProduct() {
        try {
            System.out.print("Name: ");
            String name = scanner.nextLine();
            System.out.print("Price: ");
            double price = Double.parseDouble(scanner.nextLine());
            System.out.print("Quantity: ");
            int qty = Integer.parseInt(scanner.nextLine());

            products.add(new Product(name, price, qty));
            System.out.println("Added successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number!");
        }
    }

    private static void searchProduct() {
        System.out.print("Enter name part to search: ");
        String query = scanner.nextLine().toLowerCase();
        products.stream()
                .filter(p -> p.getName().toLowerCase().contains(query))
                .forEach(System.out::println);
    }

    private static void saveProducts() {
        System.out.print("Enter path to save (e.g. data.bin): ");
        String path = scanner.nextLine();
        try {
            fileManager.save(products, path);
            System.out.println("Products saved!");
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    private static void loadProducts() {
        System.out.print("Enter path to read: ");
        String path = scanner.nextLine();
        try {
            List<Product> loaded = fileManager.load(path);
            products.clear();
            products.addAll(loaded);
            System.out.println("Loaded " + loaded.size() + " products.");
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // ----- 3 -----
    private static void taskEncryptMenu() {
        CipherWorker cipher = new CipherWorker();
        System.out.println("""
                \n--- Encryption Menu ---
                1. Encrypt file
                2. Decrypt file
                0. Back
                """);
        System.out.print("Choose: ");
        String ch = scanner.nextLine();

        try {
            switch (ch) {
                case "1" -> {
                    System.out.print("Input file: ");
                    String input = scanner.nextLine();
                    System.out.print("Output file: ");
                    String output = scanner.nextLine();
                    System.out.print("Enter key symbol: ");
                    char key = scanner.nextLine().charAt(0);
                    cipher.encryptFile(input, output, key);
                    System.out.println("File encrypted!");
                }
                case "2" -> {
                    System.out.print("Input file: ");
                    String input = scanner.nextLine();
                    System.out.print("Output file: ");
                    String output = scanner.nextLine();
                    System.out.print("Enter key symbol: ");
                    char key = scanner.nextLine().charAt(0);
                    cipher.decryptFile(input, output, key);
                    System.out.println("File decrypted!");
                }
                case "0" -> { return; }
                default -> System.out.println("Invalid choice!");
            }
        } catch (IOException e) {
            System.out.println("I/O error: " + e.getMessage());
        }
    }

    // ----- 4 ----
    private static void taskTagCount() {
        System.out.print("Enter website URL: ");
        String link = scanner.nextLine();
        try {
            Map<String, Integer> result = TagAnalyzer.countTags(new URL(link));
            System.out.println("\nSort by: 1 - Alphabetical, 2 - Frequency");
            String mode = scanner.nextLine();

            if (mode.equals("1"))
                TagAnalyzer.printAlphabetical(result);
            else
                TagAnalyzer.printByFrequency(result);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

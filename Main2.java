/*
 * @filename - Main2.java
 * @description - Main driver program to interact with user and call MyString2 methods.
 *              Handles input validation and menu display.
 * @author - Ram Goyal
*/import java.util.Scanner;


public class Main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MyString2 operations = null;  // Object will be created dynamically

        while (true) {
            System.out.println("\n========= MENU =========");
            System.out.println("1. Count Unique Palindromes");
            System.out.println("2. Fibonacci Sequence – Nth Number");
            System.out.println("3. Snake Case to Camel Case");
            System.out.println("4. Count Consonants in a String");
            System.out.println("5. Binary to Decimal Conversion");
            System.out.println("6. Characters Expansion in a String");
            System.out.println("7. Character Frequency in a String");
            System.out.println("8. Prime Number Checker");
            System.out.println("9. Number to Words Converter");
            System.out.println("10. Exit");
            System.out.print("Enter your choice: ");

            // Validate menu choice as integer
            if (!sc.hasNextInt()) {
                System.out.println("Type Mismatch! Please enter a number for menu choice.");
                sc.nextLine(); // clear invalid input
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1: // Count Unique Palindromes
                    System.out.print("Enter a string: ");
                    String palindromeInput = sc.nextLine();
                    operations = new MyString2(palindromeInput);
                    System.out.println("Unique palindromic substrings: " + operations.countUniquePalindromes());
                    break;

                case 2: // Fibonacci
                    System.out.print("Enter N for Fibonacci: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Type Mismatch! Please enter an integer.");
                        sc.nextLine();
                        break;
                    }
                    int n = sc.nextInt();
                    sc.nextLine();
                    operations = new MyString2(""); // dummy string
                    System.out.println("Nth Fibonacci number: " + operations.fibonacci(n));
                    break;

                case 3: // Snake Case to Camel Case
                    System.out.print("Enter snake_case string: ");
                    String snake = sc.nextLine();
                    operations = new MyString2(snake);
                    System.out.println("Camel Case: " + operations.snakeToCamel());
                    break;

                case 4: // Count Consonants
                    System.out.print("Enter a string: ");
                    String consonantInput = sc.nextLine();
                    operations = new MyString2(consonantInput);
                    System.out.println("Consonant count: " + operations.countConsonants());
                    break;

                case 5: // Binary to Decimal
                    System.out.print("Enter binary string: ");
                    String binary = sc.nextLine();
                    if (!binary.matches("[01]+")) {
                        System.out.println("Type Mismatch! Please enter a valid binary string.");
                        break;
                    }
                    operations = new MyString2(binary);
                    System.out.println("Decimal value: " + operations.binaryToDecimal());
                    break;

                case 6: // Character Expansion
                    System.out.print("Enter character-digit string (e.g., a1b4c3): ");
                    String expandInput = sc.nextLine();
                    if (!expandInput.matches("([a-zA-Z]\\d)+")) {
                        System.out.println("Type Mismatch! Please enter in correct format (a1b2...).");
                        break;
                    }
                    operations = new MyString2(expandInput);
                    System.out.println("Expanded string: " + operations.expandCharacters());
                    break;

                case 7: // Character Frequency
                    System.out.print("Enter a string: ");
                    String freqInput = sc.nextLine();
                    operations = new MyString2(freqInput);
                    System.out.println("Character frequencies: " + operations.charFrequency());
                    break;

                case 8: // Prime Number Checker
                    System.out.print("Enter a number: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Type Mismatch! Please enter an integer.");
                        sc.nextLine();
                        break;
                    }
                    int num = sc.nextInt();
                    sc.nextLine();
                    operations = new MyString2(""); // dummy string
                    System.out.println(operations.isPrime(num));
                    break;

                case 9: // Number to Words
                    System.out.print("Enter a number: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Type Mismatch! Please enter an integer.");
                        sc.nextLine();
                        break;
                    }
                    int number = sc.nextInt();
                    sc.nextLine();
                    operations = new MyString2(""); // dummy string
                    System.out.println("In words: " + operations.numberToWords(number));
                    break;

                case 10:
                    System.out.println("Exiting program. Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again!");
            }
        }
    }
}

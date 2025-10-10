/*
 * @filename - Main.java
 * @description - Menu-driven program to perform various string and number operations.
 *                Uses the MyString2 class for actual implementations.
 * @author - Ram Goyal
 */

import java.util.Scanner;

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
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter a string: ");
                    String palindromeInput = sc.nextLine();
                    operations = new MyString2(palindromeInput);
                    int count = operations.countUniquePalindromes();
                    System.out.println("Unique palindromic substrings: " + count);
                    break;

                case 2:
                    System.out.print("Enter N for Fibonacci: ");
                    int n = sc.nextInt();
                    operations = new MyString2(""); // dummy string
                    System.out.println("Nth Fibonacci number: " + operations.fibonacci(n));
                    break;

                case 3:
                    System.out.print("Enter snake_case string: ");
                    String snake = sc.nextLine();
                    operations = new MyString2(snake);
                    System.out.println("Camel Case: " + operations.snakeToCamel());
                    break;

                case 4:
                    System.out.print("Enter a string: ");
                    String consonantInput = sc.nextLine();
                    operations = new MyString2(consonantInput);
                    System.out.println("Consonant count: " + operations.countConsonants());
                    break;

                case 5:
                    System.out.print("Enter binary string: ");
                    String binary = sc.nextLine();
                    operations = new MyString2(binary);
                    System.out.println("Decimal value: " + operations.binaryToDecimal());
                    break;

                case 6:
                    System.out.print("Enter character-digit string (e.g., a1b4c3): ");
                    String expandInput = sc.nextLine();
                    operations = new MyString2(expandInput);
                    System.out.println("Expanded string: " + operations.expandCharacters());
                    break;

                case 7:
                    System.out.print("Enter a string: ");
                    String freqInput = sc.nextLine();
                    operations = new MyString2(freqInput);
                    System.out.println("Character frequencies: " + operations.charFrequency());
                    break;

                case 8:
                    System.out.print("Enter a number: ");
                    int num = sc.nextInt();
                    operations = new MyString2(""); // dummy string
                    System.out.println(operations.isPrime(num));
                    break;

                case 9:
                    System.out.print("Enter a number: ");
                    int number = sc.nextInt();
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

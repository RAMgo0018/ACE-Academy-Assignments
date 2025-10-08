/* 
 * @filename - Main.java
 * @description - Main class to test MyString operations using object and constructor.
 @author - Ram Goyal*/

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter initial string: ");
        String input = sc.nextLine();

        // Create object using constructor
        MyString myStr = new MyString(input);
            System.out.println("\nChoose an operation:");
            System.out.println("1. Append");
            System.out.println("2. Count Words");
            System.out.println("3. Replace");
            System.out.println("4. isPalindrome");
            System.out.println("5. Slice");
            System.out.println("6. Split");
            System.out.println("7. Max Repeat");
            System.out.println("8. Sort");
            System.out.println("9. Shift");
            System.out.println("10. Reverse");
            System.out.println("11. Exit");

            System.out.print("Enter choice (1-11): ");
            if(sc.hasNextInt()) {

            int choice = sc.nextInt();
            
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    myStr.append();
                    break;
                case 2:
                    System.out.println("Word count: " + myStr.countWords());
                    break;
                case 3:
                    myStr.replace();
                    break;
                case 4:
                    System.out.println(myStr.isPalindrome() ? "Palindrome" : "Not palindrome");
                    break;
                case 5:
                    System.out.print("Enter start index: ");
                    int start = sc.nextInt();
                    System.out.print("Enter end index: ");
                    int end = sc.nextInt();
                    System.out.println("Sliced string: " + myStr.slice(start, end));
                    break;
                case 6:
                    myStr.split();
                    break;
                case 7:
                    System.out.println("Max repeat count: " + myStr.maxRepeat());
                    break;
                case 8:
                    System.out.println("Sorted string: " + myStr.sorted());
                    break;
                case 9:
                    System.out.print("Enter shift value: ");
                    if(sc.hasNextInt()){
                    int n = sc.nextInt();
                    System.out.println("Shifted string: " + myStr.shift(n));}
                    else{
                        System.out.println("Please enter a valid integer for shift value.");
                        sc.next(); // clear invalid input
                    }
                    break;
                case 10:
                    System.out.println("Reversed string: " + myStr.reverse());
                    break;
                case 11:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        } else {
            System.out.println("Please enter a valid integer choice.");
        }
    }
}



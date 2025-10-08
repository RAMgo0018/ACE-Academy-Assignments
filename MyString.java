/* 
 * @filename - MyString.java
 * @author - Ram Goyal
 * @description - A class that performs various custom string operations without using built-in string methods.
 */

import java.util.*;

public class MyString {
    private String str; // instance variable
    Scanner sc = new Scanner(System.in);
    // Constructor
    public MyString(String str) {
        this.str = str;
    }
    // Append operation
    public void append() {
        System.out.print("Enter string to append: ");
        String toAppend = sc.nextLine();
        String result = "";

        for (int i = 0; i < this.str.length(); i++) {
            result += this.str.charAt(i);
        }
        for (int i = 0; i < toAppend.length(); i++) {
            result += toAppend.charAt(i);
        }
        this.str = result;
        System.out.println("After append: " + this.str);
    }
    // Count words
    public int countWords() {
        int count = 0;
        boolean inWord = false;
        for (int i = 0; i < this.str.length(); i++) {
            char c = this.str.charAt(i);
            if (c != ' ' && c != '\n') {
                if (!inWord) {
                    count++;
                    inWord = true;
                }
            } else {
                inWord = false;
            }
        }
        return count;
    }
    // Replace substring
  public void replace() {
    System.out.print("Enter substring to replace: ");
    String oldSub = sc.nextLine();

    // The check is now correctly structured
    if (this.str.contains(oldSub)) {
        System.out.print("Enter new substring: ");
        String newSub = sc.nextLine();

        String result = "";
        // This is your original replacement loop, unchanged.
        for (int i = 0; i <= this.str.length() - oldSub.length(); i++) {
            boolean match = true;
            for (int j = 0; j < oldSub.length(); j++) {
                if (this.str.charAt(i + j) != oldSub.charAt(j)) {
                    match = false;
                    break;
                }
            }
            if (match) {
                result += newSub;
                i += oldSub.length() - 1;
            } else {
                result += this.str.charAt(i);
            }
        }
        // You'll need to handle the remaining characters of the string if any
        // and print the result.
        // For example:
        // if (result.length() < this.str.length()) {
        //     result += this.str.substring(this.str.length() - (oldSub.length() - 1));
        // }
        System.out.println("Result: " + result);

    } else {
        // This block now correctly handles the "not found" case.
        System.out.println("Substring '" + oldSub + "' not found!");
    }
}
    // Reverse
    public String reverse() {
        String result = "";
        for (int i = this.str.length() - 1; i >= 0; i--) {
            result += this.str.charAt(i);
        }
        return result;
    }
    // Split
    public void split() {
        String word = "";
        System.out.print("Split parts: [");
        for (int i = 0; i < this.str.length(); i++) {
            if (this.str.charAt(i) != ' ') {
                word += this.str.charAt(i);
            } else {
                System.out.print(word + ", ");
                word = "";
            }
        }
        System.out.println(word + "]");
    }
    // Shift characters
    public String shift(int n) {
        String shifted = "";
        for (int i = 0; i < this.str.length(); i++) {
            char ch = this.str.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                ch = (char) ('a' + (ch - 'a' + n) % 26);
            } else if (ch >= 'A' && ch <= 'Z') {
                ch = (char) ('A' + (ch - 'A' + n) % 26);
            }
            shifted += ch;
        }
        return shifted;
    }
    // Max repeat count
    public int maxRepeat() {
        int[] freq = new int[256];
        for (int i = 0; i < this.str.length(); i++) {
            freq[this.str.charAt(i)]++;
        }
        int max = -1;
        for (int i = 0; i < 256; i++) {
            if (freq[i] > max) {
                max = freq[i];
            }
        }
        return max;
    }
    // Slice
    public String slice(int start, int end) {
        if (start < 0 || end > this.str.length() || start >= end) {
            return "Invalid indices";
        }
        String result = "";
        for (int i = 0; i < this.str.length(); i++) {
            if (i >= start && i < end) continue;
            result += this.str.charAt(i);
        }
        return result;
    }

    // Palindrome check
    public boolean isPalindrome() {
        int left = 0;
        int right = this.str.length() - 1;
        while (left < right) {
            if (this.str.charAt(left) != this.str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    // Sorted
    public String sorted() {
        int n = this.str.length();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = (int) this.str.charAt(i);
        }
        Arrays.sort(arr);
        String result = "";
        for (int i = 0; i < n; i++) {
            result += (char) arr[i];
        }
        return result;
    }
    // Getter for current string
    public String getString() {
        return this.str;
    }
}

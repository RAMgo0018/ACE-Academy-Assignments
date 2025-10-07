import java.util.*;
public class CustomStringOperations {
    public static String append(String original, Scanner sc) {
        System.out.print("Enter string to append: ");
        String toAppend = sc.nextLine();
        String result = "";
        for (int i = 0; i < original.length(); i++) {
            result += original.charAt(i);
        }
        for (int i = 0; i < toAppend.length(); i++) {
            result += toAppend.charAt(i);
        }
        return result;
    }
    public static int countWords(String str) {
        int count = 1;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c != ' ' && c!= '\n'){
                count++;
            } 
        }
        return count;
    }
    public static String replace(String str, Scanner sc) {
        System.out.print("Enter substring to replace: ");
        String oldSub = sc.nextLine();
        System.out.print("Enter new substring: ");
        String newSub = sc.nextLine();

        String result = "";
        for (int i = 0; i <= str.length() - oldSub.length(); i++) {
            boolean match = true;
            for (int j = 0; j < oldSub.length(); j++) {
                if (str.charAt(i + j) != oldSub.charAt(j)) {
                    match = false;
                    break;
                }
            }
            if (match) {
                result += newSub;
                i += oldSub.length() - 1;
            } else {
                result += str.charAt(i);
            }
        }
        if (str.length() < oldSub.length()) {
            result = str;
        } else {
            int lastIndex = str.length() - oldSub.length() + 1;
            for (int i = lastIndex; i < str.length(); i++) {
                result += str.charAt(i);
            }
        }
        return result;
    }
    public static String reverse(String str) {
        String result = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            result += str.charAt(i);
        }
        return result;
    }
    public static void split(String str) {
        String word = "";
        System.out.print("Split parts: [");
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != ' ') {
                word += str.charAt(i);
            } else{
                System.out.println(word+", ");
                word = "";
            }
        }
        System.out.println("]");
    }
    public static String shift(String str, int n) {
    String shifted = ""; 

    for (int i = 0; i < str.length(); i++) {
        char ch = str.charAt(i);  
        if (ch >= 'a' && ch <= 'z') {
            ch = (char) ('a' + (ch - 'a' + n) % 26); 
        } else if (ch >= 'A' && ch <= 'Z') {
            ch = (char) ('A' + (ch - 'A' + n) % 26);
        } else {
            
        }
        shifted += ch;  
    }
    return shifted;
}    
    public static int maxRepeat(String str)
    {
        int[] freq = new int[256];
        for(int i=0;i<str.length();i++){
            freq[str.charAt(i)]++;
        }
        int max=-1;
        for(int i=0;i<256;i++){
            if(freq[i]>max){
                max=freq[i];
            }
        }
        return max;
    }
    public static String slice(String str, int start, int end) {
    String result = "";
    for (int i = 0; i < str.length(); i++) {
        if (i >= start && i < start + end) {
            continue;
        }
        result += str.charAt(i);
    }
    return result;
}
    public static boolean ispalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public static String sorted(String str)
    {
        int n=str.length();
        int[] arr = new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=(int)str.charAt(i);
        }
        Arrays.sort(arr);

        String result="";
        for(int i=0;i<n;i++)
        {
            result+=(char)arr[i];
        }
        return result;


    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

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

        System.out.print("Enter your choice (1-10): ");
        int choice = sc.nextInt();
        sc.nextLine(); 
        switch (choice) {
            case 1:
                input = append(input, sc);
                System.out.println("Result: " + input);
                break;
            case 2:
                System.out.println("Word count: " + countWords(input));
                break;
            case 3:
                input = replace(input, sc);
                System.out.println("Result: " + input);
                break;
            case 4:
                if (ispalindrome(input)) {
                    System.out.println("The string is a palindrome.");
                } else {
                    System.out.println("The string is not a palindrome.");
                }    
                break;
            case 5:
                System.out.print("Enter start index: ");    
                int start = sc.nextInt();
                System.out.print("Enter end index: ");
                int end = sc.nextInt();
                System.out.println("Sliced string: " + slice(input, start, end));
                break;
            case 6:
                split(input);
                break;
            case 7:
                System.out.println("Maximum repeating character count: " + maxRepeat(input));
                break;
            case 8:
                System.out.println("Sorted string: " + sorted(input));
                break;
                default:
                System.out.println("Invalid choice!");
                break;
            case 9:
                    System.out.print("Enter shift value: ");
                    int n = sc.nextInt();
                    System.out.println("Shifted string: " + shift(input, n));
                    break;
            case 10:
                    System.out.println("Reversed string: " + reverse(input));
                    break;
            }
        sc.close();
    }
}

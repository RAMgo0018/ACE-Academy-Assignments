/*
 * @filename - MyString2.java
 * @description - Menu-driven program to perform various string and number operations.
 *               Uses the MyString2 class for actual implementations.
 * @author - Ram Goyal
 */
public class MyString2{

    private String str;  // Each object stores its own string

    // Constructor
    public MyString2(String str) {
        this.str = str;
    }

    // 1. Count Unique Palindromes
    public int countUniquePalindromes() {
        String[] counted = new String[str.length() * str.length()];
        int uniqueCount = 0;

        for (int start = 0; start < str.length(); start++) {
            for (int end = start; end < str.length(); end++) {
                String sub = str.substring(start, end + 1);
                if (isPalindrome(sub) && !alreadyCounted(counted, sub, uniqueCount)) {
                    counted[uniqueCount++] = sub;
                }
            }
        }
        return uniqueCount;
    }

    private boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }

    private boolean alreadyCounted(String[] arr, String s, int size) {
        for (int i = 0; i < size; i++) {
            if (arr[i].equals(s)) return true;
        }
        return false;
    }

    // 2. Fibonacci (doesn't depend on object string)
    public int fibonacci(int n) {
        if (n <= 1) return n;
        int a = 0, b = 1, c = 0;
        for (int i = 2; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return b;
    }

    // 3. Snake Case to Camel Case
    public String snakeToCamel() {
        String result = "";
        boolean toUpper = false;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == '_') {
                toUpper = true;
            } else {
                if (toUpper) {
                    result += Character.toUpperCase(c);
                    toUpper = false;
                } else {
                    result += c;
                }
            }
        }
        return result;
    }

    // 4. Count Consonants
    public int countConsonants() {
        int count = 0;
        String lower = str.toLowerCase();
        for (int i = 0; i < lower.length(); i++) {
            char c = lower.charAt(i);
            if (c >= 'a' && c <= 'z' && "aeiou".indexOf(c) == -1) {
                count++;
            }
        }
        return count;
    }

    // 5. Binary to Decimal
    public int binaryToDecimal() {
        int decimal = 0;
        int power = 1;
        for (int i = str.length() - 1; i >= 0; i--) {
            if (str.charAt(i) == '1') decimal += power;
            power *= 2;
        }
        return decimal;
    }

    // 6. Expand Characters like "a1b4" → "abbbb"
    public String expandCharacters() {
        String result = "";
        for (int i = 0; i < str.length() - 1; i += 2) {
            char ch = str.charAt(i);
            int count = str.charAt(i + 1) - '0';
            for (int j = 0; j < count; j++) result += ch;
        }
        return result;
    }

    // 7. Character Frequency like "aabccc" → "a2b1c3"
    public String charFrequency() {
        String result = "";
        int i = 0;
        while (i < str.length()) {
            char c = str.charAt(i);
            int count = 0;
            while (i < str.length() && str.charAt(i) == c) {
                count++;
                i++;
            }
            result += c + "" + count;
        }
        return result;
    }

    // 8. Prime Checker (doesn't depend on object string)
    public String isPrime(int num) {
        if (num <= 1) return "The given number is NOT prime";
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return "The given number is NOT prime";
        }
        return "The given number is PRIME";
    }

    // 9. Number to Words (doesn't depend on object string)
    private final String[] below20 = {"", "one", "two", "three", "four", "five", "six",
            "seven", "eight", "nine", "ten", "eleven", "twelve", "thirteen",
            "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"};

    private final String[] tens = {"", "", "twenty", "thirty", "forty", "fifty",
            "sixty", "seventy", "eighty", "ninety"};

    public String numberToWords(int num) {
        if (num == 0) return "zero";
        if(num<0) return "minus " + helper(-num);
        return helper(num).trim();
    }

    private String helper(int num) {
        if (num < 20) return below20[num];
        else if (num < 100)
            return tens[num / 10] + ((num % 10 != 0) ? " " + below20[num % 10] : "");
        else if (num < 1000)
            return below20[num / 100] + " hundred" + ((num % 100 != 0) ? " " + helper(num % 100) : "");
        else
            return helper(num / 1000) + " thousand" + ((num % 1000 != 0) ? " " + helper(num % 1000) : "");
    }
}

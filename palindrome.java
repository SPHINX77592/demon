public class PalindromeNumber {
    public static boolean isPalindrome(int num) {
        int originalNum = num;
        int reversedNum = 0;

        while (num > 0) {
            int digit = num % 10; // Get the last digit
            reversedNum = reversedNum * 10 + digit; 
            num /= 10; 
        }

        return originalNum == reversedNum;
    }

    public static void main(String[] args) {
        int test1 = 121;
        int test2 = 12345;
        int test3 = 12321;

        System.out.println(test1 + " is a palindrome: " + isPalindrome(test1)); // true
        System.out.println(test2 + " is a palindrome: " + isPalindrome(test2)); // false
        System.out.println(test3 + " is a palindrome: " + isPalindrome(test3)); // true
    }
}

import java.util.*;

public class Problem4 {

    public static int[] getDigits(int n) {
        int count = String.valueOf(n).length();
        int[] digits = new int[count];

        for (int i = count - 1; i >= 0; i--) {
            digits[i] = n % 10;
            n /= 10;
        }
        return digits;
    }

    public static int[] reverse(int[] arr) {
        int[] rev = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            rev[i] = arr[arr.length - 1 - i];
        }
        return rev;
    }

    public static boolean isEqual(int[] a, int[] b) {
        return Arrays.equals(a, b);
    }

    public static boolean isPalindrome(int[] digits) {
        return isEqual(digits, reverse(digits));
    }

    public static boolean isDuck(int[] digits) {
        for (int i : digits) {
            if (i == 0) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] digits = getDigits(n);

        System.out.println("Palindrome = " + isPalindrome(digits));
        System.out.println("Duck = " + isDuck(digits));
    }
}
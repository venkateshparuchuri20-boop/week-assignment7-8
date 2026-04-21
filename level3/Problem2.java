import java.util.*;

public class Problem2 {

    public static int countDigits(int n) {
        int count = 0;
        while (n > 0) {
            count++;
            n /= 10;
        }
        return count;
    }

    public static int[] getDigits(int n) {
        int count = countDigits(n);
        int[] digits = new int[count];

        for (int i = count - 1; i >= 0; i--) {
            digits[i] = n % 10;
            n /= 10;
        }
        return digits;
    }

    public static boolean isDuck(int[] digits) {
        for (int i : digits) {
            if (i == 0) return true;
        }
        return false;
    }

    public static boolean isArmstrong(int n) {
        int temp = n;
        int digits = countDigits(n);
        int sum = 0;

        while (temp > 0) {
            int d = temp % 10;
            sum += Math.pow(d, digits);
            temp /= 10;
        }
        return sum == n;
    }

    public static void largestTwo(int[] arr) {
        int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE;

        for (int i : arr) {
            if (i > max1) {
                max2 = max1;
                max1 = i;
            } else if (i > max2 && i != max1) {
                max2 = i;
            }
        }

        System.out.println("Largest = " + max1);
        System.out.println("Second Largest = " + max2);
    }

    public static void smallestTwo(int[] arr) {
        int min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE;

        for (int i : arr) {
            if (i < min1) {
                min2 = min1;
                min1 = i;
            } else if (i < min2 && i != min1) {
                min2 = i;
            }
        }

        System.out.println("Smallest = " + min1);
        System.out.println("Second Smallest = " + min2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] digits = getDigits(n);

        System.out.println("Digit Count = " + countDigits(n));
        System.out.println("Duck Number = " + isDuck(digits));
        System.out.println("Armstrong = " + isArmstrong(n));

        largestTwo(digits);
        smallestTwo(digits);
    }
}
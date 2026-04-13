public class Problem5 {
    public static boolean isSpring(int m, int d) {
        return (m == 3 && d >= 20) ||
               (m == 4 || m == 5) ||
               (m == 6 && d <= 20);
    }

    public static void main(String[] args) {
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        if (isSpring(month, day))
            System.out.println("Its a Spring Season");
        else
            System.out.println("Not a Spring Season");
    }
}
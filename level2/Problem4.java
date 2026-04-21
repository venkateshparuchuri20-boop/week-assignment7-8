import java.util.Scanner;

public class Problem4 {

    public static double convertKmToMiles(double km) {
        return km * 0.621371;
    }

    public static double convertMilesToKm(double miles) {
        return miles * 1.60934;
    }

    public static double convertMetersToFeet(double meters) {
        return meters * 3.28084;
    }

    public static double convertFeetToMeters(double feet) {
        return feet * 0.3048;
    }

    public static double convertYardsToFeet(double yards) {
        return yards * 3;
    }

    public static double convertFeetToYards(double feet) {
        return feet * 0.333333;
    }

    public static double convertMetersToInches(double meters) {
        return meters * 39.3701;
    }

    public static double convertInchesToMeters(double inches) {
        return inches * 0.0254;
    }

    public static double convertInchesToCentimeters(double inches) {
        return inches * 2.54;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value: ");
        double value = sc.nextDouble();

        System.out.println("Km to Miles = " + convertKmToMiles(value));
        System.out.println("Miles to Km = " + convertMilesToKm(value));
        System.out.println("Meters to Feet = " + convertMetersToFeet(value));
        System.out.println("Feet to Meters = " + convertFeetToMeters(value));
        System.out.println("Yards to Feet = " + convertYardsToFeet(value));
        System.out.println("Feet to Yards = " + convertFeetToYards(value));
        System.out.println("Meters to Inches = " + convertMetersToInches(value));
        System.out.println("Inches to Meters = " + convertInchesToMeters(value));
        System.out.println("Inches to Cm = " + convertInchesToCentimeters(value));

        sc.close();
    }
}
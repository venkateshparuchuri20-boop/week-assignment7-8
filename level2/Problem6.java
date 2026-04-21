import java.util.Scanner;

public class Problem6{

    public static double convertFahrenheitToCelsius(double f) {
        return (f - 32) * 5 / 9;
    }

    public static double convertCelsiusToFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    public static double convertPoundsToKg(double pounds) {
        return pounds * 0.453592;
    }

    public static double convertKgToPounds(double kg) {
        return kg * 2.20462;
    }

    public static double convertGallonsToLiters(double gallons) {
        return gallons * 3.78541;
    }

    public static double convertLitersToGallons(double liters) {
        return liters * 0.264172;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value: ");
        double value = sc.nextDouble();

        System.out.println("F to C = " + convertFahrenheitToCelsius(value));
        System.out.println("C to F = " + convertCelsiusToFahrenheit(value));
        System.out.println("Pounds to Kg = " + convertPoundsToKg(value));
        System.out.println("Kg to Pounds = " + convertKgToPounds(value));
        System.out.println("Gallons to Liters = " + convertGallonsToLiters(value));
        System.out.println("Liters to Gallons = " + convertLitersToGallons(value));

        sc.close();
    }
}
import java.util.Scanner;

public class TemperatureConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== Temperature Converter =====");

        System.out.print("Enter Temperature: ");
        double temp = sc.nextDouble();

        System.out.print("Enter Unit (C/F/K): ");
        char unit = Character.toUpperCase(sc.next().charAt(0));

        double c, f, k;

        switch (unit) {

            case 'C':
                f = (temp * 9 / 5) + 32;
                k = temp + 273.15;

                System.out.println("\nTemperature in Fahrenheit : " + f);
                System.out.println("Temperature in Kelvin     : " + k);
                break;

            case 'F':
                c = (temp - 32) * 5 / 9;
                k = c + 273.15;

                System.out.println("\nTemperature in Celsius : " + c);
                System.out.println("Temperature in Kelvin  : " + k);
                break;

            case 'K':
                c = temp - 273.15;
                f = (c * 9 / 5) + 32;

                System.out.println("\nTemperature in Celsius    : " + c);
                System.out.println("Temperature in Fahrenheit : " + f);
                break;

            default:
                System.out.println("Invalid Unit Entered.");
        }

        sc.close();
    }
}
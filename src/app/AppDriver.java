package app;

import java.util.Scanner;

public class AppDriver {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.println("What is the temperature in degrees Fahrenheit? ");
		double fInput = input.nextDouble();

		Temperature userTemp = new Temperature(fInput);
		
		System.out.println("The temperature in Celsius is " + userTemp.celsius() + " degrees.");
		System.out.println("The temperature in Kelvin is " + userTemp.kelvin() + " degrees.");

		input.close();
	}
}

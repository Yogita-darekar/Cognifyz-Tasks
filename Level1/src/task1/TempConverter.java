package task1;

import java.util.Scanner;

public class TempConverter {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the temprature value = ");
		double temp = sc.nextDouble();
		
		System.out.println("Enter the unit ('c' for Celsium , 'f' for Fahrenheit): ");
		char unit = sc.next().charAt(0);
		
		if(unit == 'c' || unit == 'C')
		{
			double fahrenheit = (temp * 9/5)+32;
			System.out.println(temp + "°C = "+fahrenheit +"°F");
		}
		else if(unit == 'f' || unit == 'F')
		{
			double celsius = (temp - 32) * 5/9;
			System.out.println(temp + "°F = " + celsius + "°C");
		}
		else
		{
			System.out.println("Invalid unit entered. Please enter 'C' or 'F'.");
		}
		
	}

}

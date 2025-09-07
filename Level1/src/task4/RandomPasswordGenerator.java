package task4;

import java.util.Random;
import java.util.Scanner;

public class RandomPasswordGenerator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String numbers = "0123456789";
        String lowercase = "abcdefghijklmnopqrstuvwxyz";
        String uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String specialChars = "!@#$%^&*()-_=+<>?";

     
        System.out.print("Enter desired password length: ");
        int length = sc.nextInt();

        System.out.print("Include numbers? (y/n): ");
        boolean includeNumbers = sc.next().equalsIgnoreCase("y");

        System.out.print("Include lowercase letters? (y/n): ");
        boolean includeLowercase = sc.next().equalsIgnoreCase("y");

        System.out.print("Include uppercase letters? (y/n): ");
        boolean includeUppercase = sc.next().equalsIgnoreCase("y");

        System.out.print("Include special characters? (y/n): ");
        boolean includeSpecial = sc.next().equalsIgnoreCase("y");

        
        String allowedChars = "";
        if (includeNumbers) allowedChars += numbers;
        if (includeLowercase) allowedChars += lowercase;
        if (includeUppercase) allowedChars += uppercase;
        if (includeSpecial) allowedChars += specialChars;

        
        if (allowedChars.isEmpty()) {
            System.out.println("Error: No character sets selected. Password cannot be generated.");
            return;
        }

        
        StringBuilder password = new StringBuilder();
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(allowedChars.length());
            password.append(allowedChars.charAt(index));
        }

     
        System.out.println("\n--- Generated Password ---");
        System.out.println(password.toString());

        sc.close();

	}

}

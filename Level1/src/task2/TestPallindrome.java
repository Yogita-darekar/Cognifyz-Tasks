package task2;

import java.util.Scanner;

public class TestPallindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string : ");
		String s = sc.nextLine();
		Pallindrome.stringPllindromeChecker(s);
		
	}

}

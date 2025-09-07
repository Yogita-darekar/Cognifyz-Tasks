package task3;

import java.util.Scanner;

public class StudentGradeChecker {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        System.out.print("Enter the number of grades: ");
        int n = sc.nextInt();

       
        int[] grades = new int[n];
        int sum = 0;

        
        for (int i = 0; i < n; i++) {
            System.out.print("Enter grade " + (i + 1) + ": ");
            grades[i] = sc.nextInt();
            sum += grades[i];
        }

        
        double average = (double) sum / n;

        // Display result
        System.out.println("\n--- Result ---");
        System.out.println("Total Grades Entered: " + n);
        System.out.println("Average Grade: " + average);

        sc.close();
	}
}

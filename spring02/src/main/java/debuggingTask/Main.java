package debuggingTask;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number: ");
		int number = sc.nextInt();
		
		ArmstrongNumber arm = new ArmstrongNumber();
		arm.checkArmstrong(number);
	}
}

// Dalila Spencer
// 2026-02-12

package dms_week4;

import java.util.Scanner;
public class Program2 {
	static Scanner userinput = new Scanner(System.in);
	public static void main(String[] args) {
		
		double result;
		result = 0;
		
		System.out.println("What is the value of x?: ");
		double x = userinput.nextDouble();
		userinput.nextLine(); 
		
		if (x < 0) {result = x * 3 + 7;}
		if (x <= 10 && x >= 0) {result = Math.pow(x, 2) + 8;}
		if (x > 10) {result = Math.pow(x, 3) - Math.pow(x , 2) * 6;}
		
		System.out.format("The result is: %.2f\n", result);
		
		
		

	}

}

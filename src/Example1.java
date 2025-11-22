import java.util.Scanner;

public class Example1 {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		System.out.println("Input number");
		int number = in.nextInt();
		
		if (number % 3 == 0) {
			System.out.println("Number " + number + " is divisible by 3");
		} else {
			System.out.println("Number " + number + " is not divisible by 3");
		}
		in.close();
	}

}

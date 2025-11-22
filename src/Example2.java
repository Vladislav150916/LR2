import java.util.Scanner;

public class Example2 {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		System.out.println("Input number");
		int number = in.nextInt();
		
		if (number % 5 == 2 && number % 7 == 1) {
			System.out.println("True");
		} else {
			System.out.println("False");
		}
		in.close();
	}

}
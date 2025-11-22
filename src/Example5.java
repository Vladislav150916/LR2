import java.util.Scanner;

public class Example5 {

	public static void main(String[] args) {
Scanner in = new Scanner(System.in);
		
		System.out.println("Input number");
		int number = in.nextInt();
		
		int thousands = number / 1000;
		System.out.println("In number " + thousands + " thousands");
		
		in.close();
	}

}

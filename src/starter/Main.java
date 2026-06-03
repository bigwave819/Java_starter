package starter;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Hello world");
		
		int hello_world = 5;
		
		double num2 = 2.5;
		boolean b = false;
		char way = 'w';
		String hellow = "hello baby";
		
		//operations
		// + - * / %		
		int x = 5;		
		int y = 7;
		
		double modulus = y % x;
		
		double div = y / (double)x;
		double d = Math.pow(x,y);
		
		int num1 = 3;
		int num3 = 6;		
		int sum = num1 + num3 ;
		
		// input and the scanners
		Scanner sc = new Scanner(System.in);
		
		String scanned = sc.nextLine();
//		int how = Integer.parseInt(scanned);
		
		// comparisons >, <, ==, !=, >=, <=, .equals
		
		boolean compare = num1 == num3;// num1 == num3, num1 > num3, num1 <= num3, num1 != num3
		//if/ if else/ if else if 
		
		if(scanned.equals("tim")) {
			System.out.println("you love tim");
		} else {
			System.out.println("You don't love tim");
		}
		
//		System.out.println(scanned);
	}

}

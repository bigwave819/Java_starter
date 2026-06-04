package starter;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		System.out.println("Hello world");
//		
//		int hello_world = 5;
//		
//		double num2 = 2.5;
//		boolean b = false;
//		char way = 'w';
//		String hellow = "hello baby";
//		
//		//operations
//		// + - * / %		
//		int x = 5;		
//		int y = 7;
//		
//		double modulus = y % x;
//		
//		double div = y / (double)x;
//		double d = Math.pow(x,y);
//		
//		int num1 = 3;
//		int num3 = 6;		
//		int sum = num1 + num3 ;
//		
//		// input and the scanners
//		Scanner sc = new Scanner(System.in);
//		
//		String scanned = sc.nextLine();
////		int how = Integer.parseInt(scanned);
//		
//		// comparisons >, <, ==, !=, >=, <=, .equals
//		
//		boolean compare = num1 == num3;// num1 == num3, num1 > num3, num1 <= num3, num1 != num3
//		//if/ if else/ if else if 
//		
//		if(scanned.equals("tim")) {
//			System.out.println("you love tim");
//		} else if(scanned.equals("hate")) {
//			System.out.println("You hate Tim bro skie");
//		} else {
//			System.out.println("You don't love tim");
//		}
		
//		System.out.println(scanned);
		
		
		//nested statements
//		System.out.print("Enter your age: ");
//		
//		Scanner sc1 = new Scanner(System.in);
//		String s = sc1.nextLine();
//		int age = Integer.parseInt(s);
//		
//		if(age >= 18) {
//			System.out.print("whats your favourite food: ");
//			String food = sc1.nextLine();
//			
//			if(food.equals("pizza")) {
//				System.out.print("Mine too");
//			} else {
//				System.out.println("Not mine buddy");
//			}
//		} else {
//			System.out.println("You can't ride");
//		}
		
		//Arrays: It's the collection of the elements of the same type
//		int[] newArr = new int[4];
//		
//		newArr[0] = 1;
//		newArr[1] = 2;
//		newArr[2] = 3;
//		newArr[3] = 4;
//		
//		int[] y = {2, 3, 4, 5, 6, 7, 8, 0, 0}; 
//		
//		int x = newArr[3];
//		System.out.println(y[4]);
		
		//For loops: it's repeating the certain values until the condition is met
		int rows = 5; // Height of the triangle

        for (int i = 1; i <= rows; i++) {
            // Inner loop 1: Prints leading spaces to center the stars
            for (int j = 1; j <= rows - i; j++) {
                System.out.print(" ");
            }
            // Inner loop 2: Prints the stars for the current row
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }
            // Moves to the next line after completing the row
            System.out.println();
        }
		
		
		
		}

}

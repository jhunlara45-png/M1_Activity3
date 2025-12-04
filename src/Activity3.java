import java.util.Scanner;
public class Activity3 {

	public static void main(String[] args) {
		Scanner xnum = new Scanner(System.in);
		
		System.out.print("Enter 1st number:"); 
		int firstno = xnum.nextInt();
		
		System.out.print("Enter 2nd number:");
		int secondno = xnum.nextInt();
		
		int sum = firstno + secondno;
		int diff = firstno - secondno;
		int product = firstno * secondno;
		int q = firstno / secondno;
		int modulo = firstno % secondno;
		
		System.out.println("Total of 1st and 2nd is: " + sum);
		System.out.println("Difference of 1st and 2nd is: " + diff);
		System.out.println("Product 1st and 2nd is: " + product);
		System.out.println("Quotient: " + q);
		System.out.println("Remainder is: " + modulo);


	}

}

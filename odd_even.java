import java.util.Scanner;

class odd_even{
	
public static void main (String[] args){
	System.out.println("Enter the number");
	Scanner imp = new Scanner(System.in);
	long num = imp.nextLong();
		if (num%2==0){
			System.out.println("The number is Even");
		}else {
			System.out.println("The number is Odd");
		 }	
    }
}
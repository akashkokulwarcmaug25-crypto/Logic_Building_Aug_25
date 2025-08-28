import java.util.Scanner;

class Area_square{

public static void main(String[] args){
	System.out.println("Enter the length of one side of square");
    Scanner obj=new Scanner(System.in);
	float l=obj.nextFloat();
	System.out.println("The area of square is: "+l*l);
}
}
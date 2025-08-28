import java.util.Scanner;

class Area_rectangle{
public static void main(String[] args){

System.out.println("Enter length and breadth of the rectangle");
Scanner obj=new Scanner(System.in);
System.out.println("Length: ");
float l=obj.nextFloat();
System.out.println("Breadth: ");
float b=obj.nextFloat();
System.out.println("\nThe area of rectangle is :"+l*b);
}
}
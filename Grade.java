import java.util.Scanner;

class Grade{
public static void main(String[] args){
System.out.println("Enter the marks in \nmaths: \nScience: \nHistory: ");
Scanner obj=new Scanner(System.in);
int mt=obj.nextInt();
int sc=obj.nextInt();
int hs=obj.nextInt();
int avg=(mt+sc+hs)/3;
System.out.println("The average of marks is: "+avg+"\n\nAccording to your average your grade is: ");
if(avg>=90){
System.out.println("A");
}
else if(avg>=70 && avg<=89){
System.out.println("B");
}
else if(avg>=50 && avg<=69){
System.out.println("C");
}
else if(avg>=30 && avg<=49){
System.out.println("D");
}
else if(avg<30){
System.out.println("E");
}
}
}
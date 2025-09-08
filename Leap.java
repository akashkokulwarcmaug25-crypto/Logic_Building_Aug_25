import java.util.Scanner;

class Leap{

public static void main(String[] args){

System.out.println("Enter the year");
Scanner obj=new Scanner(System.in);
int yr=obj.nextInt();
if((yr%4==0 && yr%100!=0)||(yr%400==0)){
System.out.println("The year is a leap year");
}
else {
System.out.println("The year is NOT a leap year");
}

}


}
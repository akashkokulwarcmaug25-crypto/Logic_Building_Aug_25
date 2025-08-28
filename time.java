import java.util.Scanner;

class time{

public static void main(String[] args){
System.out.println("Enter the time span i.e. AM/PM");
Scanner ospan=new Scanner(System.in);
String span=ospan.nextLine();
if(span.equals("PM")||span.equals("pm")){
System.out.println("It is not the morning");
}else if(span.equals("AM")||span.equals("am")){
	System.out.println("Enter the time as per 12 hr clock system");
	int t=ospan.nextInt();
	if(t>5 && t<12){
		System.out.println("Good Morning");
	}
	else {
		System.out.println("It's midnight or pre-dawn");
	}
}
else if(!span.equals("AM")||!span.equals("am")){
	System.out.println("please enter the valid time span");
}
}
}



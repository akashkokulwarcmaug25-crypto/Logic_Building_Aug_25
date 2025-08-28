import java.util.Scanner;

class Greatest{
public static void main(String[] args){
System.out.println("Enter the three numbers");
Scanner obj=new Scanner(System.in);
int a=obj.nextInt();
int b=obj.nextInt();
float c=obj.nextFloat();

if(a>b){
	if(a>c){
	System.out.println(a+" is greatest among all");
	}else{
    System.out.println(c+" is greatest among all");
	}
}
else {
if(b>c){
    System.out.println(b+" is greatest among all");
}
else{
    System.out.println(c+" is greatest among all");
	}

}

}

}
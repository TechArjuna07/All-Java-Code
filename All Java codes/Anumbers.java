import java.util.Scanner;
public class Anumbers
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		int num=sc.nextInt();
		 
		 int originalNum=num;
		 int result=0;
		 while(originalNum!=0)
		 {
		 	int digit=originalNum%10;
		 	result=result+(digit*digit+digit);
		 	double  originalNum=originalNum/0;
		 }
		 if(result==num)
		 {
		 	System.out.println("an");
		 }
		 else{
		 	System.out.println("nan");
		 }
	}
}
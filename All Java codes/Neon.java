import java.util.Scanner;
public class Neon
{
	public static void main(String[] args) 
	{
	   Scanner sc=new Scanner (System.in);
	   System.out.println("enter the number");
	   int num=sc.nextInt();

	  int squareNum=num*num;
	  int result=0;
	  while(squareNum!=0)
	  {
	  	int digits=squareNum%10;
	  	result=result+digits;
	  	squareNum/=10;
	  }
	  if(result==num)
	  {
	  	System.out.println("Neon number");
	  }	
	  else
	  {
	  	System.out.println("not Neon number");
	  }
	}
}
import java.util.Scanner;
public class calculator2
{
	public static void main(String[] args) 
	{
		String yn;
	   do
	   {
	   	  Scanner sc=new Scanner(System.in);
	    System.out.println("Enter the first number");
	    int num1=sc.nextInt();
	    System.out.println("Enter the second number");
	    int num2=sc.nextInt();
	    System.out.println("Enter the Symbol(+,-,*,/)");
	    String sym=sc.next();
	    int res;
	    switch(sym)
	    {
	    case "+":res=num1+num2;
	    	System.out.println("Adition is "+res);
	    	break;
	    case "-":res=num1-num2;
	    	System.out.println("Subtraction is "+res);
	    	break;
	    case "*":res=num1*num2;
	    	System.out.println("Multipiction is "+res);
	    	break;
	    case "/":res=num1/num2;
	    	System.out.println("Diviston is "+res);
	    	break;
	    default:
	    	System.out.println("invalid Symbol");
	    }
	    System.out.println("Do you want to continue(pres y to continue and pres n exit)");
	    yn=sc.next();

	   }while(yn.equals("y")||yn.equals("Y"));	
	}
}
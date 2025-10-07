import java.util.Scanner;
public class Bhageshkitchen 
{
	public static void main(String[] args) 
	{
	    Scanner sc=new Scanner (System.in);
	    System.out.println("*****welcome To My kitchen*****");
	    System.out.println("***Enter Your Op***");
	    System.out.println("1.order poha ");
	    System.out.println("2.order idly ");
	    System.out.println("3.order medu vada ");
	    System.out.println("4.order vada pav ");
	    System.out.println("5.order Butter Chicken :");
	    

	    int option=sc.nextInt();

	    switch (option) 
	    {
	    	case 1:
	    		  {
                  System.out.println(" thank you for orderin poha ");
                  }
                  break;
	    	    
	    	    case 2:
	    		{
                  System.out.println("thank you for orderin idly  ");
                  break;
	    	    }
	    	    case 3:
	    		{
                  System.out.println("thank you for orderin mendu vada ");
                  break;
	    	    }
	    	    case 4:
	    		{
                  System.out.println("thank you for orderin vada pav ");
                  break;
	    	    }
	    	    case 5:
	    		{
                  System.out.println("thank you for orderin Butter Chicken ");
                  break;
	    	    }
	    	     case 6:
	    		{
                                    System.out.println("thank you for using this application");
                                    break;
                  
	    	    }
	    	     
	    	default:
	    		{
	    			System.out.println("Invalid option chutiya");
	    		}
	    }

	}
}
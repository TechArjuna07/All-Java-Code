import java.util.Scanner;
class Squareroot
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num=sc.nextInt();

		double t;
		double squareroot=num/2;

		do
		{
			t=squareroot;
			squareroot=((t+(num/t))/2);
		}while((t-squareroot)!=0);

		System.out.println(squareroot);

	}
}
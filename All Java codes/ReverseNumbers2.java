import java.util.Scanner;
public class ReverseNumbers2
 {

    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter the number");
        int number =sc.nextInt(); 
        int num = 0;

        
        for (int ex = number; ex!= 0; ex /= 10) {
            int tint = ex % 10;
            num = num * 10 + intr;
        }

        System.out.println("The reverse of ");
        System.out.print(num);
    }
}
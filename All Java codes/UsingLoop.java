
public class UsingLoop {
    public static void main(String[] args) {
      
        int number =100; 

        
        for (int i = 1; i <= number; i++) {
            if (i % 2 == 0) {
                System.out.println(i + " is even.");
            } else {
                System.out.print(i + " is odd.");
            }
        }
    }
}



import java.util.Scanner;
public class ReverseNumbers2
 {

    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter the number");
        int number =sc.nextInt(); 
        int num = 0;

        
        for (int ex = number; ex!= 0; ex /= 10) {
            int digit = ex % 10;
            num = num * 10 + digit;
        }

        System.out.println("The reverse of ");
        System.out.print(num);
    }
}
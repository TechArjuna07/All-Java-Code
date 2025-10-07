public class ReverseNumbers {

    public static void main(String[] args) {
        int number = 123; // Number to reverse
        int reversedNumber = 0;

        // Using a for loop to reverse the number
        for (int temp = number; temp != 0; temp /= 10) {
            int digit = temp % 10;
            reversedNumber = reversedNumber * 10 + digit;
        }

        System.out.println("The reverse of " + number + " is " + reversedNumber);
    }
}
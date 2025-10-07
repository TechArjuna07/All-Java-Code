public class PatternA8 {
    public static void main(String[] args) {
        char letter = 'a';
        int count = 1;
        for (int i = 1; i <= 5; i++) 
        {
            for (int j = 1; j <= i; j++) 
            {
                System.out.print(letter + " ");
                letter++;
                count++;
            }
            System.out.println();
        }
    }
}

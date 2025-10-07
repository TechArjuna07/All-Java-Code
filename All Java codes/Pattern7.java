public class Pattern7 {
    public static void main(String[] args) {
        char alphabet = 'a';
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(alphabet + " ");
                alphabet++;
            }
            System.out.println();
            alphabet = 'a'; 
        }
    }
}

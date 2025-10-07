public class NumericPatt5 {
    public static void main(String[] args) {
        int num = 1;
        
        for (int i = 1; i <= 5; i++) {
            for (int j = i; j >= 1; j--) {
                System.out.print(num + " ");
                num--;
            }
            num += i + 1;
            System.out.println();
        }
    }
}

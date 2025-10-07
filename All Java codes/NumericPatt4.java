public class NumericPatt4 {
    public static void main(String[] args) {
        int c =0;
        
        for (int i = 1; i <= 5; i++) 
        {
            c= c+1;
            int a=c;
            for (int j = i; j >= 1; j++) 
            {
                System.out.print(c--+ " ");
                c--;
            }
            c=a;
            System.out.println();
        }
    }
}

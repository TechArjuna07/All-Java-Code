public class LoopE4
{
	public static void main(String[] args) {
		 for (char ch=48;ch<=122 ;ch++ ) {
		 	if(!((ch>=58 && ch<=64)||(ch>=91 && ch<=96)))
		 	System.out.print(ch+" ");			
		 }
	}
}
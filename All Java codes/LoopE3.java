public class LoopE3
{
	public static void main(String[] args) {
		for (char ch=48;ch<=122 ;ch++ )
			if( ((ch>=65 && ch<=90)||(ch>=97 && ch<=122)))
			System.out.print(ch+" ");
	}
}
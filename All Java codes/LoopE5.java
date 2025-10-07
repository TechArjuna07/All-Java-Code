public class LoopE5
{
	public static void main(String[] args) 
	{
	     for(char ch = 0; ch < 256; ch++)
	     if (!Character.isLetterOrDigit(ch) && !Character.isWhitespace(ch))
	   
	     System.out.print(ch+ " ");	
	}
}
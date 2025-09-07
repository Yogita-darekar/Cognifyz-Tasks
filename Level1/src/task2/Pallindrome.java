package task2;

public class Pallindrome {
	public static void stringPllindromeChecker(String s)
	{
		//s.toLowerCase();
		String reversed = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            reversed += s.charAt(i);
        }
		if(s.equals(reversed))
        {
        	System.out.println("The given string is Pallindrome.");
        }
        else
        {
        	System.out.println("The given string is not Pallindrome.");
        }
	}

}

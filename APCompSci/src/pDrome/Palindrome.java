package pDrome;

public class Palindrome {
	/** Takes a string str and returns a new string
	* with all spaces removed.
	*/

	public static String removeSpaces(String str)
	{
		String newStr = str.replaceAll("\\s", "");
		return newStr;
	}
	 

	/** Takes a string str and returns a new string
	* with the characters reversed, as described in part (a).
	*/
	public static String reverseString(String str)
	{ 
	    String gnirtS = "";
	    String strNS = removeSpaces(str);
	    for(int i = strNS.length() - 1; i >= 0; i--) {
	        gnirtS += strNS.charAt(i);
		}
		return gnirtS;
	}

	 

	/** Determines whether str is a palindrome and prints a message
	* indicating the result, as described in part (b).
	* Precondition: str contains only lowercase letters and spaces.
	*/
	public static void palindromeChecker(String str)
	{
		String rts = reverseString(str);
		String strNS = removeSpaces(str);
		if(strNS.equals(rts)) System.out.println(str + " is a palindrome");
		else System.out.println(str + " is not a palindrome");
	}

}

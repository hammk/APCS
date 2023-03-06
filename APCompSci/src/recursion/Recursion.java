package recursion;

/**
 * @author humzahkha0143
 */

public class Recursion {

    /**
     * Gives sum of all digits in given num.
     * @param num - Multi-digit
     * @return summation of num's digits
     */
    public static long sumOfDgits (long num) {
        if(num <= 0) throw new IllegalArgumentException("Negative number.");
        
        if (num == 1) return 1;
        return (num % 10) + sumOfDgits(num / 10);
    }
    
    /**
     * Multiplies num1 by itself num2 amount of times.
     * @param num1 - Base of exponent.
     * @param num2 - Exponential power.
     * @return num1^num2
     */
    public static long baseExp (int num1, int num2) {
        if(num1 <= 0) throw new IllegalArgumentException("Negative number.");
        if(num2 == 0) return 1;
        if(num2 == 1) return num1;
        return num1 * baseExp(num1, num2 - 1);
    }
    
    /**
     * Takes characters of a string and reverses them.
     * @param in - String to reverse.
     * @return "hello" -> "olleh"
     */
    public static String makeBackwards(String in) {
        int ln = in.length();
        if(ln == 1) return in.substring(0, 1);
        String ch = in.substring(ln - 1);
        
        return ch + makeBackwards(in.substring(0, ln - 1));
    }
    
    /**
     * 
     * @param a - Array of Ints.
     * @param l - Length of Array.
     * @return
     */
    public static int array(int[] a, int l) {
        if(l == 1) return a[0];
        
        return array(a, l - 1);
    }
    
    /**
     * 
     * @param dgts - Series of digits in a single int.
     * @param num - 
     * @return
     */
    public static int cntDig(int dgts, int num) {
        if(num >= 10) throw new IllegalArgumentException("num exceeds one digit!");
        
        return 5;
    }

}

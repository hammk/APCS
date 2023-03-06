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
    public static long sumOfDigits (long num) {
        if(num <= 0) throw new IllegalArgumentException("Negative number.");
        
        if (num == 1) return 1;
        return (num % 10) + sumOfDigits(num / 10);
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
     * Determines the lowest number in an array using recursion.
     * It cycles through an array, storing the lowest number it
     * can find.
     * @param a - Array of Ints.
     * @param l - Length of Array.
     * @return
     */
    public static int findMinimum(int[] a, int l) {
        
        int min = 0;
        if(l == 1) return a[0];
        
        if(findMinimum(a, l - 1) < a[l - 1])
            min = findMinimum(a, l - 1);
                    
        return min;
    }
    
    /**
     * 
     * @param dgts - Series of digits in a single int.
     * @param num - Number below 10 to extrapolate from dgts.
     * @return cnt - Amount of times num has been extrapolated.
     */
    public static int cntDig(int dgts, int num) {
        int cnt = 0;
        
        if(num >= 10) throw new IllegalArgumentException("num exceeds one digit!");
        if(dgts == 1) return 1;
        
        if(cntDig(dgts % 10, num) == num) cnt++;
        
        return cnt;
    }

}

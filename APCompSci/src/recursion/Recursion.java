package recursion;

/**
 * @author humzahkha0143
 */

public class Recursion {

    /**
     * Gives sum of all digits in given num.
     * There are two parts, one that finds the
     * specific digits in num through recursion,
     * and the second part adds those digits.
     * @param num
     * @return summation of num's digits
     */
    public static int getRecursion (int num) {
        if(num <= 0) throw new IllegalArgumentException("Negative number.");
        
        if (num == 1) return 1;
        return (num % 10) + getRecursion(num / 10);
    }
    
    public static int baseExp (int num1, int num2) {
        if(num1 <= 0 || num2 <= 0) throw new IllegalArgumentException("Negative number.");
        if(num2 == 1) return num1;
        return num1 * baseExp(num1, num2 - 1);
    }

}

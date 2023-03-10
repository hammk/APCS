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
     * It cycles through an array, comparing the stored lowest
     * number to the number the array is on. If the array's number
     * is lower than the lowest number, it is stored.
     * @param a - Array of Ints.
     * @param l - Length of Array.
     * @return Smallest number in array.
     */
    public static int findMinimum(int[] arrayA, int len) {
        
        int min = 0;
        if(len == 1) return arrayA[0];
        min = Math.min(findMinimum(arrayA, len - 1), arrayA[len - 1]);
                    
        return min;
    }
    
    /**
     * It counts the number of times a digit appears in a long number.
     * It takes the mod of the given int dgts, and compares them with
     * given int num. If so, a recursive call is made with dgts being
     * divided by 10. When dgts is 0, any matches will be tallied up
     * and returned.
     * @param dgts - Series of digits in a single int.
     * @param num - Number below 10 to extrapolate from dgts.
     * @return cnt - Amount of times num has been extrapolated.
     */
    public static int cntDig(int dgts, int num) {
        int dt = 0;
        
        if(num >= 10) throw new IllegalArgumentException("num exceeds one digit!");
        if(dgts == 0) return 0;
        
        dt = dgts % 10;
        if(dt == num) return 1 + cntDig(dgts / 10, num);
        return cntDig(dgts / 10, num);
    }
    
    /**
     * It translates given int num into binary form.
     * The quotient of num / 2 is recursed, and the
     * remainder is concantenated on the return value.
     * @param num - Number to convert to binary.
     * @return num = 45 -> 101010
     */
    public static String convertToBinary(int num) {
        if(num < 0) throw new IllegalArgumentException("num is negative!");
        if(num == 0) return "";
                
        int rd = num % 2;
        int qt = num / 2;
        
        return convertToBinary(qt) + rd + "";
    }
    
    /**
     * It translates given int num into octal form.
     * The quotient of num / 8 is recursed, and the
     * remainder is concantenated on the return value.
     * @param num - Number to convert to cotal.
     * @return num = 45 -> 52
     */
    public static String convertToOctal(int num) {
        if(num < 0) throw new IllegalArgumentException("num is negative!");
        if(num == 0) return "";
                
        int rd = num % 8;
        int qt = num / 8;
        
        return convertToOctal(qt) + rd + "";
    }
    
    /**
     * It translates given int num into hex form.
     * The result of num % 16 is stored; if it is
     * above 10, it is wrapped to A-F in a switch
     * case and printed before recursing num / 16.
     * If the result is below 10, it is printed.
     * @param num
     */
    public static void convertToHex(int num) {
        if(num < 0) throw new IllegalArgumentException("num is negative!");
        if(num / 16 != 0) {
            
            int rd = num % 16;
            String choice = "";
            
            switch(rd) {
                case 15 : choice = "F";
                case 14 : choice = "E";
                case 13 : choice = "D";
                case 12 : choice = "C";
                case 11 : choice = "B";
                case 10 : choice = "A";
                default : convertToHex(num / 16);
            }
            
            System.out.println(choice);
        }
        else {
            System.out.print(num);
        }
        
    }
    
    /**
     * It first calulates if array's length is even.
     * If so, it just returns the middle index. If it
     * is odd, search recursively for the two middle
     * values and divide them.
     * @param array - Array to calculate median.
     * @param st - Starting value. Must be within array's range.
     * @param en - Ending value. Must be within array's range.
     * @return array = {2, 4, 5, 6, 7, 23, 70, 300, st = 0, en = 7 should return 6.5
     */
    public static double getMedian(int[] array, int st, int en) {
        if(array.length <= en) throw new ArrayIndexOutOfBoundsException("Ending value out of bounds!");
        if(st < 0) throw new ArrayIndexOutOfBoundsException("Negative starting value!");
        
        if((en - st) % 2 == 0) return array[array.length / 2];
        return getMedian(array, st + 1, en);
    }
    
    /**
     * birsday
     */
    public static String birb() {
        return "\n  ---------       /-- \n / \"HAPPY  \\     /-\\ \n/  BIRSDAY  \\   |. .|\n\\  AP COMP  / ~ | V |\n \\   SCI!\" /    |----\\ \n  ---------     |    ⁀⁀\\ \n                |       \\ \n                \\∖_____∕/\n                  || ||\n                 <=/ <=/\n";
    }
    
    /**
     * It translates given int num into hex form.
     * The result of num % 16 is stored; if it is
     * above 10, it is wrapped to A-F in a switch
     * case and returned after recursing num / 16.
     * If the result is below 10, it is printed.
     * @param num
     */
    public static String convertToHex(double num) {
        if(num < 0) throw new IllegalArgumentException("num is negative!");
        if(num / 16.0 != 0) {
            
            int rd = (int) (num % 16);
            String choice = "";
            
            switch(rd) {
                case 15 : choice = "F";
                case 14 : choice = "E";
                case 13 : choice = "D";
                case 12 : choice = "C";
                case 11 : choice = "B";
                case 10 : choice = "A";
                default : convertToHex(num / 16);
            }
            
            return choice;
            
        }
        return("" + num);
        
    }
    
    /**
     * 
     * @param arr - Integer array.
     * @param st - Index to begin looking at.
     * @param len - Number to search for.
     * @return
     */
    public static int findInt(int[] arr, int st, int len) {
        int min = 0;
        if(st == 0) return arr[0];
        
                    
        return min;
    }
    
    /**
     * 
     * @param height
     * @return
     */
    public static int numTriRows(int height) {
        if(height < 0) height = Math.abs(height);
        if(height == 0);
        return 5;
    }

}

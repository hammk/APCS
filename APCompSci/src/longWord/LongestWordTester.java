package longWord;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Class that picks out the longest word in a given text file. aha
 * @author humzahkha0143
 *
 */

public class LongestWordTester {

    public static void main(String[] args) throws FileNotFoundException {
        
        Scanner in = new Scanner(System.in);
        System.out.print("Type in filename to read: ");
        String fn = in.next();   
        
        
        FileReader fr = null;
        //try {
            
            fr = new FileReader(fn);
            
        //} catch (FileNotFoundException e) {
            
        //    System.out.println("Please input a proper filename!\nYou may also input the full path of the file: ");
        //    fn = in.next();
        //    try {fr = new FileReader(fn);} catch (FileNotFoundException e1) { throw e1;} finally {in.close();}
            
        //}
        Scanner tx = new Scanner(fr);
        
        
        int length = 0;
        String winner = "";
        in.useDelimiter(" ");
        while(tx.hasNext()) {
            String temp = tx.next();
            if(temp.length() > length) { 
                winner = temp;
                length = temp.length();
            }
        }
        length = winner.length();
        tx.close();
        
        
        Scanner nC = new Scanner(System.in);
        System.out.println(winner + "\nType in a name for the output file: ");
        String name = nC.next();
        nC.close();
        
        
        System.out.println("Writing to " + name + "...");
        PrintWriter txt = new PrintWriter(name + ".txt");
        txt.write(winner);
        txt.close();
        
        in.close();
        
        System.out.println("\n  ---------       /-- \n / \"HAPPY  \\     /-\\ \n/  BIRSDAY  \\   |. .|\n\\  AP COMP  / ~ | V |\n \\   SCI!\" /    |----\\ \n  ---------     |    ⁀⁀\\_______ \n                |       \\ _/--/ \n                \\∖_____∕/ \n                  || ||\n                 <=/ <=/\n");
        
    }

}

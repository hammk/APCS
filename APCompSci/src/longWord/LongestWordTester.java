package longWord;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.Scanner;

public class LongestWordTester {

    public static void main(String[] args) throws FileNotFoundException {

        FileReader fr = new FileReader("C:/Users/humzahkha0143/compscigit/APCompSci/APCompSci/src/longWord/data.txt");
        Scanner in = new Scanner(fr);
        
        int length = 0;
        String winner = "";
        
        while(in.hasNext()) if(in.nextLine().length() > length) {
            winner = in.nextLine();
            length = winner.length() + 1;
        }
        
        in.close();
        
        System.out.println(length + "\n" + winner + "\n Type in a name for the output file: ");
        Scanner n = new Scanner(System.in);
        String name = n.next();
        n.close();
        System.out.println("Writing to " + name + "...");
        
        PrintWriter txt = new PrintWriter(name + ".txt");
        txt.write(winner);
        txt.close();
        
        System.out.println("\n  ---------       /-- \n / \"HAPPY  \\     /-\\ \n/  BIRSDAY  \\   |. .|\n\\  AP COMP  / ~ | V |\n \\   SCI!\" /    |----\\ \n  ---------     |    ⁀⁀\\_______ \n                |       \\ _/--/ \n                \\∖_____∕/ \n                  || ||\n                 <=/ <=/\n");
        
    }

}

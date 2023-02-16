package longWord;

import java.io.FileNotFoundException;
import java.io.FileReader;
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
        System.out.println(length + "\n" + winner);
        in.close();

    }

}

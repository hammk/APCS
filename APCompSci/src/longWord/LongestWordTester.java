package longWord;

import java.io.FileReader;
import java.util.Scanner;

public class LongestWordTester {

    public static void main(String[] args) {

        
        
        FileReader fr = new FileReader("data.txt");
        Scanner in = new Scanner(fr);
        
        int length = 0;
        
        try {
            while(in.hasNext()) {
                if(in.nextLine().length() > length) length = in.nextLine().length();
            };
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            System.out.println(length);
            in.close();
        }
        
        

    }

}

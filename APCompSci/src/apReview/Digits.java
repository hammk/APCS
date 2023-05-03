package apReview;

import java.util.ArrayList;

public class Digits {
    private ArrayList<Integer> digitList;
    
    public Digits(int num) {
        digitList = new ArrayList<Integer>();
        int chosen = num;
        while(chosen / 10 != 0) {
            digitList.add(chosen % 10);
            chosen /= 10;
        }
        digitList.add(num);
    }
    
    public boolean isStrictlyIncreasing() {
        return true;
    }
    
}

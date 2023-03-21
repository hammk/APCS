package arrayListAscend;

import java.util.ArrayList;

public class ALTest {

    public static void main(String[] args) {
        ArrayList<String> strs = new ArrayList<String>();
        
        strs.add("crablox");
        strs.add("the steam deck is 10% off");
        strs.add("thirty seven after six");
        strs.add("hp smart card keyboard");
        
        System.out.println(strs.toString());
        
        InsertionSorter is = new InsertionSorter(strs);
        is.sort();
        
        System.out.println(strs.toString());

    }

}

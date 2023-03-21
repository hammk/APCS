package arrayListAscend;

import java.util.ArrayList;

public class ALTest {

    public static void main(String[] args) {
        ArrayList<Integer> ints = new ArrayList<Integer>();
        
        ints.add(1);
        ints.add(2314);
        ints.add(754);
        ints.add(753);
        
        System.out.println(ints.toString());
        
        InsertionSorter is = new InsertionSorter(ints);
        is.sort();
        
        System.out.println(ints.toString());

    }

}

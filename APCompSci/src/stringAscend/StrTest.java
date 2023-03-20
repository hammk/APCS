package stringAscend;

public class StrTest {

    public static void main(String[] args) {
        String[] strs = {"the fuhny","the funny","h","d","ipsd","f"};
        
        InsertionSorter is = new InsertionSorter(strs);
        MergeSorter ms = new MergeSorter(strs);
        SelectionSorter ss = new SelectionSorter(strs);
        
        //is.sort();
        //ms.sort();
        //ss.sort();
        
        for(int i = 0; i < strs.length; i++) {
            System.out.println(strs[i] + " ");
        }

    }

}

package descending;

public class DescTester {

    @SuppressWarnings("unused")
    public static void main(String[] args) {
        int[] a = {52, 68, 24, 98, 43, 75};
        for(int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        
        InsertionSorter iA = new InsertionSorter(a);
        MergeSorter mA = new MergeSorter(a);
        SelectionSorter sA = new SelectionSorter(a);
        
        //iA.sort();
        //mA.sort();
        sA.sort();
        System.out.println();
        for(int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        
        
    }

}

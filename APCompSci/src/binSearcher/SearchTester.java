package binSearcher;

import java.util.Arrays;

public class SearchTester {

    public static void main(String[] args) {

        int[] nums = {0, 1, 4, 9, 16, 25, 36, 49, 64, 81};
        BinarySearcher search = new BinarySearcher(nums);
        
        System.out.println(search.search(81));
        
        System.out.println(search.search(10));
        System.out.println(Arrays.binarySearch(nums, 10));

    }

}

package XChart;

/**
 * This class has a single static method
 * that returns a multiplication table as
 * a two-dimensional array.
 * @author humzahkha0143
 */
public class XChart {
    
    /**
     * This method creates a 2D array then enters two nested for loops;
     * the first one cycling through the rows and executing the second
     * loop on their columns, which determines if the column index is
     * at zero, assigning the given index to it's space. If not, then
     * the row/column indexes the space is on are multiplied and
     * stored in the space. When the row loop is completed, the
     * completed 2D array is returned.
     * @param largestVal - Size of the multiplication table.
     * @return
     */
    public static int[][] xChartMaker(int largestVal) {
        
        int[][] table = new int[largestVal][largestVal];
        int row, col;
        
        for(row = 0; row < largestVal; row++) {
            
            for(col = 0; col < largestVal - 1; col++) {
                if(col != 0)
                    table[row][col] = row*col;
                else
                    table[row][col] = col;
            }
            if(row != 0)
                table[row][col] = row*col;
            else
                table[row][col] = row;
            
        }
        
        return table;
    }
    
    
}

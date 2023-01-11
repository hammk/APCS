package XChart;

/**
 * Write a description of class MultiplicationChartTester here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class XChartTester
{
    public static void main(String[] args)
    {
        int x = 16;
        
        int[][] multiChart = XChart.xChartMaker(x);
        System.out.print("    ");
        for(int r = 1; r< multiChart.length; r++)
        {
            
            System.out.format("%4d", r);
        }
        System.out.println();
        
        for(int row = 1; row< multiChart.length; row++)
        {
            System.out.format("%4d", row);
            for(int col = 1; col < multiChart[row].length; col++)
            {                
                System.out.format("%4d", multiChart[row][col]);
            }
            System.out.println();
        }
    }
}

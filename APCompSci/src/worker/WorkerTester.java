package worker;

/**
   This class tests class Worker and its subclasses.
*/

public class WorkerTester 
{
   public static void main(String[] args)
   {
      Worker sal = new SalariedWorker("Mickey", 40);
      Worker hr = new HourlyWorker("Daisy", 40);
      System.out.println(sal.computePay(30));
      System.out.println("Expected: 1600");
      System.out.println(hr.computePay(30));
      System.out.println("Expected: 1200");
      System.out.println(sal.computePay(50));
      System.out.println("Expected: 1600");
      System.out.println(hr.computePay(50));
      System.out.println("Expected: 2200");     
 

   }
}
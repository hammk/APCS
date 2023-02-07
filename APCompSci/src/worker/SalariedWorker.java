package worker;

/**
 * @author humzahkha0143
 */

public class SalariedWorker extends Worker {

    /**
     * Default constructor; defines name of worker and their rate. 
     * (Precondition: Name is a human name, Rate is reasonable by union standards.)
     * @param n - Worker Name
     * @param r - Worker Rate
     */
    public SalariedWorker(String n, double r) {
        super(n, r);
        // TODO Auto-generated constructor stub
    }

    /**
     * Regardless of hours worked, return the Worker's rate by 40.
     * (Postcondition: If Sal's rate is $40/hr, if he works 50 hours $1600 will be returned. He will also get $1600 if he works 30 hours.)
     * @param hrs - Hours of work.
     * @return getRate()
     */
    @Override
    public double computePay(int hrs) {
        return super.getRate() * 40;
    }

}

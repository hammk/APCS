/**
 * 
 */
package worker;

/**
 * @author humzahkha0143
 *
 */
public class SalariedWorker extends Worker {

    /**
     * @param n
     * @param r
     */
    public SalariedWorker(String n, double r) {
        super(n, r);
        // TODO Auto-generated constructor stub
    }

    /* (non-Javadoc)
     * @see worker.Worker#computePay(int)
     */
    @Override
    public double computePay(int hrs) {
        if(hrs <= 40) return super.getRate() * hrs;
        return (super.getRate() * 1.5) * hrs;
    }

}

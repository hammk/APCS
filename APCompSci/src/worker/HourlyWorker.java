package worker;

/**
 * @author humzahkha0143
 */

public class HourlyWorker extends Worker {

    /**
     * Default constructor; defines name of worker and their rate. 
     * (Precondition: Name is a human name, Rate is reasonable by union standards.)
     * @param n - Worker Name
     * @param r - Worker Rate
     */
    public HourlyWorker(String n, double r) {
        super(n, r);
    }

    /**
     * If hours worked is at or below 40, give hourly wage.
     * If above 40, multiply rate by 1.5 and return pay with
     * that number.
     * (Postcondition: If Sal's rate is $40/hr, if he works 50 hours he should get $2200. If he works 30 hours he should get $1200.)
     * @param hrs - Hours of work.
     * @return getRate()
     */
    @Override
    public double computePay(int hrs) {
        if(hrs <= 40) return super.getRate() * hrs;
        return (super.getRate() * 40) + ((hrs - 40) * (super.getRate() * 1.5));
        
    }

}

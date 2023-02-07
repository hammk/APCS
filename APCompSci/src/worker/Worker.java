package worker;

/**
 * @author humzahkha0143
 */

public abstract class Worker {

    private double rate;
    @SuppressWarnings("unused")
    private String name;
    
    /**
     * Default constructor; defines name of worker and their rate. 
     * (Precondition: Name is a human name, Rate is reasonable by union standards.)
     * @param n - Worker Name
     * @param r - Worker Rate
     */
    public Worker(String n, double r) {
        rate = r;
        name = n;
    }

    /**
     * @return the rate
     */
    public double getRate() {
        return rate;
    }
    
    /**
     * Multiplies rate by hours. 
     * (Precondition: hrs is a reasonable amount of hours for a person to work, usually 8.)
     * @param hrs
     */
    public abstract double computePay(int hrs);
    
}

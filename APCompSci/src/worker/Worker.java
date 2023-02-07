package worker;

public abstract class Worker {

    private double rate;
    @SuppressWarnings("unused")
    private String name;
    
    /**
     * 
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
    
    public abstract double computePay(int hrs);
    
}

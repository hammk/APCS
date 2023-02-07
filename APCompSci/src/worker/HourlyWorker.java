package worker;

public class HourlyWorker extends Worker {

    public HourlyWorker(String n, double r) {
        super(n, r);
    }

    /**
     * An hourly worker gets paid an hourly wage for the
     * actual hours worked, if hours worked are at most 
     * 40 hours. If hours worked more than 40 hours, the
     * hourly worker gets paid time and a half for the
     * excess. (i.e. 50 hours worked; 40 hours at regular
     * rate, 10 hour at rate and a half)
     * 
     * If hours worked is at or below 40, give hourly wage.
     */
    @Override
    public double computePay(int hrs) {
        if(hrs <= 40) return super.getRate() * hrs;
        return (super.getRate() * 1.5) * hrs;
    }

}

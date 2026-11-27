package pizda;

public class LeaseContract extends Contract {
    private String address;
    private double monthlyRent;
    private int termMonths;

    public LeaseContract(String title, int pageCount, String paperFormat, String counterparty, boolean signed, String address, double monthlyRent, int termMonths) {
        super(title, pageCount, paperFormat, counterparty, monthlyRent * termMonths, signed);
        this.address = address;
        this.monthlyRent = monthlyRent;
        this.termMonths = termMonths;
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    public double getMonthlyRent() {
        return monthlyRent;
    }
    public void setMonthlyRent(double monthlyRent) {
        this.monthlyRent = monthlyRent;
    }

    public int getTermMonths() {
        return termMonths;
    }
    public void setTermMonths(int termMonths) {
        this.termMonths = termMonths;
    }

    public double getTotalRent() {
        return monthlyRent * termMonths;
    }

    public void extend(int months) {
        termMonths += months;
        setAmount(getTotalRent());
        System.out.println("Срок аренды продлён на " + months + " мес. Новый срок: " + termMonths + " мес.");
    }

    public double calculateDeposit() {
        return monthlyRent * 2;
    }
}

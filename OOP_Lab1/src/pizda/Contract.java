package pizda;

public class Contract extends PaperDocument {
    private String counterparty;
    private double amount;
    private boolean signed;

    public Contract(String title, int pageCount, String paperFormat, String counterparty, double amount, boolean signed) {
        super(title, pageCount, paperFormat);
        this.counterparty = counterparty;
        this.amount = amount;
        this.signed = signed;
    }

    public String getCounterparty() {
        return counterparty;
    }
    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getAmount() {
        return amount;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }

    public boolean isSigned() {
        return signed;
    }
    public void setSigned(boolean signed) {
        this.signed = signed;
    }

    public void sign() {
        signed = true;
        System.out.println("Договор с " + counterparty + " подписан");
    }

    public boolean isLegallyValid() {
        return signed && amount > 0;
    }

    public double getAmountWithVat(double vatPercent) {
        return amount * (1 + vatPercent / 100);
    }
}


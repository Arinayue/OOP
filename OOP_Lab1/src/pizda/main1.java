package pizda;

public class main1 {
    public static void main(String[] args) {
        LeaseContract lease = new LeaseContract("Договор аренды помещения", 5, "A4", "Алексом", false, "ул. Пушкина, 10, дом Калатушкина", 30000, 12);
        PaperDocument doc = (PaperDocument) lease;
        System.out.println(lease.toString());
        lease.printCopies(2);
        System.out.println("Сколько нужно листов для двух сторонней печати: " + lease.countSheetsDuplex());

        System.out.println("\n");
        System.out.println("Действителен до подписи? " + lease.isLegallyValid());
        lease.sign();
        System.out.println("Действителен после подписи? " + lease.isLegallyValid());
        System.out.println("Сумма с НДС 20%: " + lease.getAmountWithVat(20));

        System.out.println("\n");
        System.out.println("Аренда за весь срок: " + lease.getTotalRent());
        lease.extend(6);
        System.out.println("Сумма договора после продления: " + lease.getAmount());
        System.out.println("Залог: " + lease.calculateDeposit());
    }
}

public class BillDiscount {

    public static double calculateFinalAmount(double billAmount) {

        double discount = 0;

        if (billAmount > 5000) {
            discount = billAmount * 0.10;

        } else if (billAmount >= 2000 && billAmount <= 5000) {
            discount = billAmount * 0.05;
        }

        return billAmount - discount;
    }

    public static void main(String[] args) {

        double bill1 = 6000;
        double bill2 = 3000;
        double bill3 = 1500;

        System.out.println("Final Amount for 6000: "
                + calculateFinalAmount(bill1));

        System.out.println("Final Amount for 3000: "
                + calculateFinalAmount(bill2));

        System.out.println("Final Amount for 1500: "
                + calculateFinalAmount(bill3));
    }
}
package tp7;

public class Bitcoin implements PaymentMethod {
    private String walletAddress;
    private double balanceBTC;

    public Bitcoin(String walletAddress, double balanceBTC) {
        this.walletAddress = walletAddress;
        this.balanceBTC = balanceBTC;
    }

    @Override
    public boolean pay(double amount) {
        // ici on suppose que 1 BTC = 1000 pour simplifier
        double amountBTC = amount / 1000.0;
        if (balanceBTC >= amountBTC) {
            balanceBTC -= amountBTC;
            System.out.printf("Bitcoin (%s) : payé %.4f BTC, reste %.4f BTC%n",
                    walletAddress, amountBTC, balanceBTC);
            return true;
        } else {
            System.out.printf("Bitcoin (%s) : fond insuffisant (%.4f)<%.4f>%n",
                    walletAddress, balanceBTC, amountBTC);
            return false;
        }
    }

    @Override
    public boolean refund(double amount) {
        double amountBTC = amount / 1000.0;
        balanceBTC += amountBTC;
        System.out.printf("Bitcoin (%s) : remboursé %.4f BTC, solde %.4f BTC%n",
                walletAddress, amountBTC, balanceBTC);
        return true;
    }

    @Override
    public String getName() {
        return "Bitcoin[" + walletAddress + "]";
    }
}
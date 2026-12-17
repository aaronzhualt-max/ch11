public class VendingMachine {
    private static int totalSold = 0;

    private String itemName;
    private int stock;
    private int price;
    private int credit;

    public VendingMachine(String itemName, int stock, int price) {
        this.itemName = itemName;
        this.stock = stock;
        this.price = price;
        this.credit = 0;
    }

    public static int getTotalSold() {
        return totalSold;
    }

    public int getCredit() {
        return credit;
    }

    public boolean isSoldOut() {
        return stock <= 0;
    }

    public boolean insert(int cents) {
        if (isSoldOut() || cents <= 0) {
            return false;
        }
        credit += cents;
        return true;
    }

    public int purchase() {
        if (isSoldOut() || credit < price) {
            return -1;
        }
        int change = credit - price;
        credit = 0;
        stock--;
        totalSold++;
        return change;
    }

    public int cancel() {
        int refund = credit;
        credit = 0;
        return refund;
    }

    public String toString() {
        return itemName + ": " + stock + " left @ " + price + "c, credit " + credit + "c";
    }
}

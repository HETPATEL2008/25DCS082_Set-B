package kitchen.model;

public abstract class Counter implements Runnable {

    private final String name;
    private final String[] items;
    private final DaySales daySales;
    private int bills;
    private int rejected;
    private int amount;

    protected Counter(String name, String[] items, DaySales daySales) {
        this.name = name;
        this.items = items;
        this.daySales = daySales;
    }

    protected abstract int extraCharge();

    @Override
    public void run() {
        for (String item : items) {
            try {
                int price = Menu.price(item) + extraCharge();

                Thread.sleep(50);

                int billNumber = daySales.issueBill(price);
                bills++;
                amount += price;

                System.out.println(
                        String.format("B%02d", billNumber) + " " + name + " " + item + " Rs. " + price
                );

            } catch (ItemUnavailableException e1) {
                rejected++;
                System.out.println(name + " rejected: " + e1.getMessage());

            } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public String getName() {
        return name;
    }

    public int getBills() {
        return bills;
    }

    public int getRejected() {
        return rejected;
    }

    public int getAmount() {
        return amount;
    }
}

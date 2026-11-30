class ReliefItem {
    private int id;
    private String name;
    private int quantity;
    private int lowStockLimit;

    public ReliefItem(int id, String name,
                      int quantity, int lowStockLimit) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.lowStockLimit = lowStockLimit;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getLowStockLimit() {
        return lowStockLimit;
    }

    public void addStock(int amount) {
        quantity = quantity + amount;
    }

    public boolean issueStock(int amount) {
        if (amount > 0 && amount <= quantity) {
            quantity = quantity - amount;
            return true;
        }

        return false;
    }

    public void displayInfo() {
        System.out.println("Item ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Available Quantity: " + quantity);
        System.out.println("Low Stock Limit: " + lowStockLimit);

        if (quantity <= lowStockLimit) {
            System.out.println("WARNING: Low Stock!");
        }

        System.out.println("-------------------------");
    }
}

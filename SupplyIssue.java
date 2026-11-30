class SupplyIssue {
    private int missionId;
    private String itemName;
    private int quantity;

    public SupplyIssue(int missionId, String itemName, int quantity) {
        this.missionId = missionId;
        this.itemName = itemName;
        this.quantity = quantity;
    }

    public void displayInfo() {
        System.out.println("Mission ID: " + missionId);
        System.out.println("Item: " + itemName);
        System.out.println("Issued Quantity: " + quantity);
        System.out.println("-------------------------");
    }
}

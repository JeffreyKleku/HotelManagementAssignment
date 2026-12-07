public class MedicalEquipment {
    private static final double DEPRECIATION_RATE = 0.10; // 10% per year

    private String equipmentId;
    private String equipmentName;
    private String manufacturer;
    private double purchasePrice;

    public MedicalEquipment(String equipmentId, String equipmentName,
                            String manufacturer, double purchasePrice) {
        if (purchasePrice <= 0) {
            throw new IllegalArgumentException("Purchase price must be greater than zero.");
        }
        this.equipmentId = equipmentId;
        this.equipmentName = equipmentName;
        this.manufacturer = manufacturer;
        this.purchasePrice = purchasePrice;
    }

    public String getEquipmentId() { return equipmentId; }
    public String getEquipmentName() { return equipmentName; }
    public String getManufacturer() { return manufacturer; }
    public double getPurchasePrice() { return purchasePrice; }

    public void displayEquipmentDetails() {
        System.out.println("Equipment ID  : " + equipmentId);
        System.out.println("Name          : " + equipmentName);
        System.out.println("Manufacturer  : " + manufacturer);
        System.out.printf("Purchase Price: %.2f%n", purchasePrice);
    }

    // Straight-line depreciation: 10% of the original price per year, never below zero
    public double calculateDepreciatedValue(int years) {
        if (years < 0) {
            throw new IllegalArgumentException("Years cannot be negative.");
        }
        double value = purchasePrice - (purchasePrice * DEPRECIATION_RATE * years);
        return Math.max(value, 0.0);
    }
}
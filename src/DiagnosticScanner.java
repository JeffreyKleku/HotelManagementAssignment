public class DiagnosticScanner extends MedicalEquipment {
    private String scanningType;
    private int maximumScanDuration; // minutes

    public DiagnosticScanner(String equipmentId, String equipmentName, String manufacturer,
                             double purchasePrice, String scanningType, int maximumScanDuration) {
        super(equipmentId, equipmentName, manufacturer, purchasePrice);
        this.scanningType = scanningType;
        this.maximumScanDuration = maximumScanDuration;
    }

    public String getScanningType() { return scanningType; }
    public int getMaximumScanDuration() { return maximumScanDuration; }

    @Override
    public void displayEquipmentDetails() {
        super.displayEquipmentDetails();
        System.out.println("Scanning Type : " + scanningType);
        System.out.println("Max Duration  : " + maximumScanDuration + " minutes");
    }
}
public class PatientMonitor extends MedicalEquipment {
    private int numberOfChannels;
    private boolean portable;

    public PatientMonitor(String equipmentId, String equipmentName, String manufacturer,
                          double purchasePrice, int numberOfChannels, boolean portable) {
        super(equipmentId, equipmentName, manufacturer, purchasePrice);
        this.numberOfChannels = numberOfChannels;
        this.portable = portable;
    }

    public int getNumberOfChannels() { return numberOfChannels; }
    public boolean isPortable() { return portable; }

    @Override
    public void displayEquipmentDetails() {
        super.displayEquipmentDetails();
        System.out.println("Channels      : " + numberOfChannels);
        System.out.println("Portable      : " + (portable ? "Yes" : "No"));
    }
}
public class LaboratoryService extends MedicalService {
    private int numberOfTests;
    private double costPerTest;

    public LaboratoryService(String serviceCode, String patientName, String serviceDate,
                             int numberOfTests, double costPerTest) {
        super(serviceCode, patientName, serviceDate);
        this.numberOfTests = numberOfTests;
        this.costPerTest = costPerTest;
    }

    @Override
    public double calculateCharge() {
        return numberOfTests * costPerTest;
    }

    @Override
    public void displayServiceDetails() {
        super.displayServiceDetails();
        System.out.println("Service Type : Laboratory");
        System.out.println("Tests        : " + numberOfTests + " @ " + costPerTest);
    }
}
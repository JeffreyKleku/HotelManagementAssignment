public abstract class MedicalService {
    protected String serviceCode;
    protected String patientName;
    protected String serviceDate;

    public MedicalService(String serviceCode, String patientName, String serviceDate) {
        this.serviceCode = serviceCode;
        this.patientName = patientName;
        this.serviceDate = serviceDate;
    }

    public abstract double calculateCharge();

    public void displayServiceDetails() {
        System.out.println("Service Code : " + serviceCode);
        System.out.println("Patient Name : " + patientName);
        System.out.println("Service Date : " + serviceDate);
    }
}
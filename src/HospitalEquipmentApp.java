public class HospitalEquipmentApp {
    public static void main(String[] args) {
        MedicalEquipment[] equipment = {
            new PatientMonitor("PM001", "VitalCare 500", "Philips", 12000.00, 6, true),
            new PatientMonitor("PM002", "CardioWatch X2", "GE Healthcare", 18500.50, 8, false),
            new DiagnosticScanner("DS001", "MRI Scanner 3T", "Siemens", 950000.00, "MRI", 60),
            new DiagnosticScanner("DS002", "CT Scanner Pro", "Canon", 620000.00, "CT", 30)
        };

        System.out.println("===== EQUIPMENT DETAILS =====");
        for (MedicalEquipment e : equipment) {
            e.displayEquipmentDetails();
            System.out.println("----------------------------");
        }

        System.out.println("\n===== DEPRECIATED VALUE AFTER 3 YEARS =====");
        for (MedicalEquipment e : equipment) {
            System.out.printf("%-16s : %.2f%n", e.getEquipmentName(), e.calculateDepreciatedValue(3));
        }

        double total = 0;
        for (MedicalEquipment e : equipment) {
            total += e.getPurchasePrice();
        }
        System.out.printf("%nTotal original purchase value: %.2f%n", total);

        System.out.println("\n===== TESTING =====");
        System.out.printf("Depreciated value after 0 years (%s): %.2f%n",
                equipment[0].getEquipmentName(), equipment[0].calculateDepreciatedValue(0));

        try {
            equipment[0].calculateDepreciatedValue(-2);
        } catch (IllegalArgumentException ex) {
            System.out.println("Invalid years handled: " + ex.getMessage());
        }

        try {
            new PatientMonitor("PM999", "Faulty", "Test", 0, 4, true);
        } catch (IllegalArgumentException ex) {
            System.out.println("Invalid price handled: " + ex.getMessage());
        }
    }
}
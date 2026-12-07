import java.util.ArrayList;
import java.util.List;

public class HospitalBillingManager {
    public static void main(String[] args) {
        List<MedicalService> services = new ArrayList<>();
        services.add(new LaboratoryService("LAB001", "Kwame Mensah", "2026-11-10", 5, 45.00));
        services.add(new LaboratoryService("LAB002", "Ama Owusu", "2026-11-11", 3, 60.00));
        services.add(new ImagingService("IMG001", "Kofi Boateng", "2026-11-12", "MRI", 800.00, 150.00));
        services.add(new ImagingService("IMG002", "Esi Addo", "2026-11-13", "X-Ray", 120.00, 0.00));
        services.add(new ConsultationService("CON001", "Yaw Darko", "2026-11-14", "Cardiology", 100.00, 250.00));
        services.add(new ConsultationService("CON002", "Abena Sarpong", "2026-11-15", "General", 80.00, 0.00));

        System.out.println("===== SERVICE DETAILS AND CHARGES =====");
        double total = 0;
        MedicalService mostExpensive = services.get(0);

        for (MedicalService s : services) {
            s.displayServiceDetails();
            double charge = s.calculateCharge(); // polymorphic call
            System.out.printf("Charge       : %.2f%n", charge);
            System.out.println("----------------------------");

            total += charge;
            if (charge > mostExpensive.calculateCharge()) {
                mostExpensive = s;
            }
        }

        System.out.printf("%nTotal amount payable: %.2f%n", total);

        System.out.println("\n===== MOST EXPENSIVE SERVICE =====");
        mostExpensive.displayServiceDetails();
        System.out.printf("Charge       : %.2f%n", mostExpensive.calculateCharge());
    }
}
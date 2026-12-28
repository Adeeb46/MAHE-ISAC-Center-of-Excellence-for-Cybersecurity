import model.Appointment;
import model.Doctor;
import model.Patient;
import service.HospitalService;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        HospitalService service = new HospitalService();

        Doctor drMehta = service.addDoctor("Dr. Ananya Mehta", "Cardiology");
        Doctor drRao = service.addDoctor("Dr. Vikram Rao", "General Medicine");

        Patient p1 = service.registerPatient("Aarav Sharma", 29, "Routine Checkup");
        Patient p2 = service.registerPatient("Neha Kulkarni", 44, "Chest Discomfort");

        Appointment a1 = service.bookAppointment(p1.getId(), drRao.getId(), LocalDateTime.now().plusDays(1));
        Appointment a2 = service.bookAppointment(p2.getId(), drMehta.getId(), LocalDateTime.now().plusDays(2));
        service.updateAppointmentStatus(a1.getId(), "COMPLETED");

        System.out.println("--- Doctors ---");
        service.listDoctors().forEach(System.out::println);

        System.out.println("\n--- Patients ---");
        service.listPatients().forEach(System.out::println);

        System.out.println("\n--- Appointments ---");
        service.listAppointments().forEach(System.out::println);
        System.out.println("Updated reference: " + a2.getId());
    }
}

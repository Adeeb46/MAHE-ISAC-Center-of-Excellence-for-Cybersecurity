package service;

import model.Appointment;
import model.Doctor;
import model.Patient;

import java.time.LocalDateTime;
import java.util.*;

public class HospitalService {
    private final Map<Integer, Patient> patients = new LinkedHashMap<>();
    private final Map<Integer, Doctor> doctors = new LinkedHashMap<>();
    private final Map<Integer, Appointment> appointments = new LinkedHashMap<>();

    private int patientSeq = 1;
    private int doctorSeq = 1;
    private int appointmentSeq = 1;

    public Patient registerPatient(String name, int age, String ailment) {
        Patient patient = new Patient(patientSeq++, name, age, ailment);
        patients.put(patient.getId(), patient);
        return patient;
    }

    public Doctor addDoctor(String name, String specialization) {
        Doctor doctor = new Doctor(doctorSeq++, name, specialization);
        doctors.put(doctor.getId(), doctor);
        return doctor;
    }

    public Appointment bookAppointment(int patientId, int doctorId, LocalDateTime time) {
        Patient patient = patients.get(patientId);
        Doctor doctor = doctors.get(doctorId);
        if (patient == null || doctor == null) {
            throw new IllegalArgumentException("Invalid patient ID or doctor ID.");
        }
        Appointment appointment = new Appointment(appointmentSeq++, patient, doctor, time);
        appointments.put(appointment.getId(), appointment);
        return appointment;
    }

    public void updateAppointmentStatus(int appointmentId, String status) {
        Appointment appt = appointments.get(appointmentId);
        if (appt == null) {
            throw new IllegalArgumentException("Appointment not found: " + appointmentId);
        }
        appt.setStatus(status);
    }

    public List<Patient> listPatients() { return new ArrayList<>(patients.values()); }
    public List<Doctor> listDoctors() { return new ArrayList<>(doctors.values()); }
    public List<Appointment> listAppointments() { return new ArrayList<>(appointments.values()); }
}

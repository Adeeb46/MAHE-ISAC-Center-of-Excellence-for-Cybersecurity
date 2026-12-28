package model;

import java.time.LocalDateTime;

public class Appointment {
    private final int id;
    private final Patient patient;
    private final Doctor doctor;
    private final LocalDateTime scheduledAt;
    private String status;

    public Appointment(int id, Patient patient, Doctor doctor, LocalDateTime scheduledAt) {
        this.id = id;
        this.patient = patient;
        this.doctor = doctor;
        this.scheduledAt = scheduledAt;
        this.status = "SCHEDULED";
    }

    public int getId() { return id; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return String.format(
            "Appointment[id=%d, patient='%s', doctor='%s', time=%s, status=%s]",
            id, patient.getName(), doctor.getName(), scheduledAt, status
        );
    }
}

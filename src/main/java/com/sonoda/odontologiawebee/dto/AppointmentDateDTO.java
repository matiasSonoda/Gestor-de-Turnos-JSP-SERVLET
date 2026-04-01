package com.sonoda.odontologiawebee.dto;
import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentDateDTO {
    private Long id;
    private LocalDate date;
    private LocalTime time;
    private String patientCondition;
    
    private Long dentist;
    private Long patient;

    public AppointmentDateDTO() {
    }

    public AppointmentDateDTO(Long id, LocalDate date, LocalTime time, String patientCondition, Long dentist, Long patient) {
        this.id = id;
        this.date = date;
        this.time = time;
        this.patientCondition = patientCondition;
        this.dentist = dentist;
        this.patient = patient;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public String getPatientCondition() {
        return patientCondition;
    }

    public void setPatientCondition(String patientCondition) {
        this.patientCondition = patientCondition;
    }

    public Long getDentist() {
        return dentist;
    }

    public void setDentist(Long dentist) {
        this.dentist = dentist;
    }

    public Long getPatient() {
        return patient;
    }

    public void setPatient(Long patient) {
        this.patient = patient;
    }

    
}

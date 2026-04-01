package com.sonoda.odontologiawebee.model.entity;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name="appointment_date")
@NamedQuery(
        name="AppointmentDate.findByIdPatient",
        query="SELECT p FROM AppointmentDate p WHERE a.patient = :idPatient")
@NamedQuery(
        name="AppointmentDate.findByIdDentist",
        query="SELECT d FROM AppointmentDate d WHERE d.dentist = :idDentist"
)
public class AppointmentDate implements Serializable {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Temporal(TemporalType.DATE)
    private LocalDate date;
    private LocalTime time;
    private String patientCondition;

    @ManyToOne
    @JoinColumn(name="appointments", referencedColumnName="id")
    private Dentist dentist;

    @ManyToOne
    @JoinColumn(name="appointments", referencedColumnName="id")
    private Patient patient;
    
    public AppointmentDate() {
    }

    public AppointmentDate(LocalDate date, LocalTime time, String patientCondition, Dentist dentist, Patient patient) {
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

    public Dentist getDentist() {
        return dentist;
    }

    public void setDentist(Dentist dentist) {
        this.dentist = dentist;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }
    
    

    
    
    
}

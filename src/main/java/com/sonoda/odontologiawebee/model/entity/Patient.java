package com.sonoda.odontologiawebee.model.entity;

import com.sonoda.odontologiawebee.model.entity.AppointmentDate;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import javax.persistence.Entity;
import javax.persistence.OneToMany;

@Entity
public class Patient extends Person implements Serializable{
   
    private boolean hasMedicalCoverage;
    private String bloodType;
    
    @OneToMany(mappedBy="patient")
    private List<AppointmentDate> appointments;
 
    public Patient() {
        super();
    }

    public Patient(boolean hasMedicalCoverage, String bloodType, List<AppointmentDate> appointments, Long id, String dni, String nombre, String apellido, String telefono, String direccion, LocalDate fechaNacimiento) {
        super(id, dni, nombre, apellido, telefono, direccion, fechaNacimiento);
        this.hasMedicalCoverage = hasMedicalCoverage;
        this.bloodType = bloodType;
        this.appointments = appointments;
    }

    public boolean isHasMedicalCoverage() {
        return hasMedicalCoverage;
    }

    public void setHasMedicalCoverage(boolean hasMedicalCoverage) {
        this.hasMedicalCoverage = hasMedicalCoverage;
    }

    public String getBloodTyoe() {
        return bloodType;
    }

    public void setBloodTyoe(String bloodType) {
        this.bloodType = bloodType;
    }

    public List<AppointmentDate> getAppointments() {
        return appointments;
    }

    public void setAppointments(List<AppointmentDate> appointments) {
        this.appointments = appointments;
    }
    
    

   
}

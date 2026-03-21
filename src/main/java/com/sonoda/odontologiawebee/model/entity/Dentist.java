package com.sonoda.odontologiawebee.model.entity;

import com.sonoda.odontologiawebee.model.entity.User;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

@Entity
public class Dentist extends Person implements Serializable{
    
    private String specialty;
    @OneToOne()
    @JoinColumn(name="user_id", referencedColumnName = "id")
    private User user;
    
    @OneToMany(mappedBy="dentist")
    private List<AppointmentDate> appointments;

    public Dentist() {
        super();
    }   

    public Dentist(String specialty, User user, List<AppointmentDate> appointments, Long id, String dni, String nombre, String apellido, String telefono, String direccion, Date fechaNacimiento) {
        super(id, dni, nombre, apellido, telefono, direccion, fechaNacimiento);
        this.specialty = specialty;
        this.user = user;
        this.appointments = appointments;
    }
    
    

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<AppointmentDate> getAppointments() {
        return appointments;
    }

    public void setAppointments(List<AppointmentDate> appointments) {
        this.appointments = appointments;
    }
    
    

}
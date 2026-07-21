package com.sonoda.odontologiawebee.dto;

import com.sonoda.odontologiawebee.model.entity.AppointmentDate;
import com.sonoda.odontologiawebee.model.entity.Person;
import com.sonoda.odontologiawebee.model.entity.User;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;


public class DentistDTO extends Person implements Serializable{
    
    private String specialty;

    private Long idUser;
    

    private List<AppointmentDate> appointments;

    public DentistDTO() {
        super();
    }   

    public DentistDTO(String specialty, Long idUser, List<AppointmentDate> appointments, Long id, String dni, String nombre, String apellido, String telefono, String direccion, LocalDate fechaNacimiento) {
        super(id, dni, nombre, apellido, telefono, direccion, fechaNacimiento);
        this.specialty = specialty;
        this.idUser = idUser;
        this.appointments = appointments;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public Long getIdUser() {
        return idUser;
    }

    public void setIdUser(Long idUser) {
        this.idUser = idUser;
    }

    public List<AppointmentDate> getAppointments() {
        return appointments;
    }

    public void setAppointments(List<AppointmentDate> appointments) {
        this.appointments = appointments;
    }
    
}

package com.sonoda.odontologiawebee.model.service;

import com.sonoda.odontologiawebee.dto.AppointmentDateDTO;
import com.sonoda.odontologiawebee.model.dao.AppointmentDateJpaDAO;
import com.sonoda.odontologiawebee.model.dao.PatientJpaDAO;
import com.sonoda.odontologiawebee.model.dao.DentistJpaDAO;
import com.sonoda.odontologiawebee.model.dao.exceptions.NonexistentEntityException;
import com.sonoda.odontologiawebee.model.entity.AppointmentDate;
import com.sonoda.odontologiawebee.model.entity.Dentist;
import com.sonoda.odontologiawebee.model.entity.Patient;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


public class AppointmentDateService {

    private AppointmentDateJpaDAO appointmentJPA = new AppointmentDateJpaDAO();
    private DentistJpaDAO dentistJPA = new DentistJpaDAO();
    private PatientJpaDAO patientJPA = new PatientJpaDAO();
    private List<String> errorList = new ArrayList<>();
    
    public List<AppointmentDate> getDatesForPatient(Long idPatient) {
        return appointmentJPA.findByPatientId(idPatient);
    }

    public List<AppointmentDate> getDatesForDentist(Long idDentist) {
        return appointmentJPA.findByDentistId(idDentist);
    }

    //TODO Realizar comprobación de errores a la hora de crear un turno y
    //devolver una lista de errores acumulados
    public List<String> createAppointment(AppointmentDateDTO appointmentDTO) {
        
        Dentist dentist = dentistJPA.findDentist(appointmentDTO.getDentist());
        Patient patient = patientJPA.findPatient(appointmentDTO.getPatient());
        
        AppointmentDate appointment = new AppointmentDate();
        appointment.setDate(appointmentDTO.getDate());
        appointment.setPatientCondition(appointmentDTO.getPatientCondition());
        appointment.setDentist(dentist);
        appointment.setPatient(patient);
        appointmentJPA.create(appointment);
        return errorList;
    }

    //TODO Agregar correctamente responsabilidad de excepción en service
    public void deleteAppointment(Long appointmentId){
        try {
            appointmentJPA.destroy(appointmentId);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(AppointmentDateService.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}

package com.sonoda.odontologiawebee.model.service;

import com.sonoda.odontologiawebee.dto.DentistDTO;
import com.sonoda.odontologiawebee.model.dao.DentistJpaDAO;
import com.sonoda.odontologiawebee.model.dao.UserDAO;
import com.sonoda.odontologiawebee.model.entity.Dentist;
import com.sonoda.odontologiawebee.model.entity.User;

public class DentistService {
    
    private UserDAO userDAO = new UserDAO();
    private DentistJpaDAO dentistDAO= new DentistJpaDAO();

    public DentistService() {
    }
    
    public void createDentist(DentistDTO dto){
        User user = userDAO.findUser(dto.getIdUser());
        Dentist dentist = new Dentist();
        dentist.setNombre(dto.getNombre());
        dentist.setApellido(dto.getApellido());
        dentist.setDni(dto.getDni());
        dentist.setDireccion(dto.getDireccion());
        dentist.setFechaNacimiento(dto.getFechaNacimiento());
        dentist.setSpecialty(dto.getSpecialty());
        dentist.setTelefono(dto.getTelefono());
        dentist.setUser(user);
        dentistDAO.create(dentist);
    }
}

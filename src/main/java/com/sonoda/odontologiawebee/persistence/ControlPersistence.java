/*package com.sonoda.odontologiawebee.persistence;

import com.sonoda.odontologiawebee.model.entity.User;
import com.sonoda.odontologiawebee.persistence.exceptions.NonexistentEntityException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


public class ControlPersistence {

    public ControlPersistence() {
    }
    
    HorarioJpaController horaJPA = new HorarioJpaController();
    OdontologoJpaController odontoJPA = new OdontologoJpaController();
    PacienteJpaController pacienteJPA = new PacienteJpaController();
    PersonaJpaController persoJPA = new PersonaJpaController();
    ResponsableJpaController responJPA = new ResponsableJpaController();
    SecretarioJpaController secreJPA = new SecretarioJpaController();
    TurnoJpaController turnJPA = new TurnoJpaController();
    UserDAO userJPA = new UserDAO();

    public void createUser(User usu) {
        userJPA.create(usu);
    }

    public List<User> getUsers() {
        return userJPA.findUsuarioEntities();
    }

    public void deleteUser(Long id) {
        try {
            userJPA.destroy(id);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(ControlPersistence.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public User getUser(Long id) {
        return userJPA.findUser(id);
    }

    public void updateUser(User user) {
        try {
            userJPA.edit(user);
        } catch (Exception ex) {
            Logger.getLogger(ControlPersistence.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public User validateUsername(String username) {
        return userJPA.findByUsername(username);
    }
    
}*/

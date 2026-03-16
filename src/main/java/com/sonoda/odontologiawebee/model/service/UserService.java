package com.sonoda.odontologiawebee.model.service;

import com.sonoda.odontologiawebee.dto.UserDTO;
import java.util.List;
import com.sonoda.odontologiawebee.model.entity.User;
import com.sonoda.odontologiawebee.model.dao.UserDAO;
import com.sonoda.odontologiawebee.persistence.exceptions.NonexistentEntityException;
import com.sonoda.odontologiawebee.util.EmailHasher;
import com.sonoda.odontologiawebee.util.PasswordHasher;
import com.sonoda.odontologiawebee.util.UserHasher;
import com.sonoda.odontologiawebee.util.UsernameHasher;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class UserService {
    
    private UserHasher userHasher = new UserHasher();
    private List<String> errorList = new ArrayList<>();

    public UserService() {
    }
    
    private final UserDAO userDAO = new UserDAO();
    
    public List<String> createUser(UserDTO dto){
        errorList.addAll(userHasher.validateForCreationUser(dto));
        if (!errorList.isEmpty()){
            return errorList;
        }
        User user = new User(); 
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        PasswordHasher.HashResult hashResult = PasswordHasher.hashForRegister(dto.getPassword());
        user.setPassword(hashResult.getResult());
        user.setSalt(hashResult.getSalt());
        user.setRol(dto.getRol());
        userDAO.create(user); 
        return errorList;
    }

    public List<User> getUsers() {
        return userDAO.findUserEntities();
    }

    public void deleteUser(Long id) {        
        try {
            userDAO.destroy(id);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(UserService.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public User getUser(Long id) {
        return userDAO.findUser(id);
    }

    public List<String> updateUser(UserDTO dto){
        try {
            errorList.addAll(userHasher.validateForEditUser(dto));
            if(!errorList.isEmpty()){
                return errorList;
            }
            User user = userDAO.findUser(dto.getId());
            if(user == null){
                errorList.add("El usuario no existe");
                return errorList;
            }
            if(!dto.getUsername().equals(user.getUsername()) && !dto.getUsername().isBlank()){
                user.setUsername(dto.getUsername());
            }
            if(!dto.getEmail().equals(user.getEmail()) && !dto.getEmail().isBlank()){
                user.setEmail(dto.getEmail());
            }
            if(!dto.getPassword().isBlank()){
                PasswordHasher.HashResult result = PasswordHasher.hashForRegister(dto.getPassword());
                user.setPassword(result.getResult());
                user.setSalt(result.getSalt());
            }
            if(!dto.equals(user.getRol()) &&!dto.getRol().isBlank()){
                user.setRol(dto.getRol());
            }
            userDAO.edit(user);
        } catch (Exception ex) {
            Logger.getLogger(UserService.class.getName()).log(Level.SEVERE, null, ex);
            return errorList;
        }
        return errorList;
    }

    public User validateUser(String username){
        return userDAO.findByUsername(username);
    }
    
    public User validateEmail(String email){
        return userDAO.findByEmail(email);
    }
    
    public User validateLogin(String username, String password) {
        User userBdd = validateUser(username);
        boolean isPasswordValid = false;
        if(userBdd != null){
            isPasswordValid = PasswordHasher.validatePassword(password, userBdd.getPassword(), userBdd.getSalt());
        }
        if(isPasswordValid){
            return userBdd;
        }
        return null;
    }
}

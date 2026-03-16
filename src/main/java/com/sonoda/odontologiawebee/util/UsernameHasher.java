package com.sonoda.odontologiawebee.util;

import com.sonoda.odontologiawebee.model.dao.UserDAO;
import com.sonoda.odontologiawebee.model.entity.User;
import java.util.ArrayList;
import java.util.List;

public class UsernameHasher {
    
    private static final UserDAO userDAO = new UserDAO();
    private static List<String> errorsList = new ArrayList<>();
    
    public static List<String> validateUsername(String username){
        List<String> errors = new ArrayList<>();
        if (username == null || username.trim().isEmpty()){
            errors.add("El nombre de usuario no puede estar vacio.");
            return errors;
        }
        String trimmed = username.trim();
        if(trimmed.length() < 4){
            errors.add("El nombre de usuario debe tener al menos 4 caracteres.");
        }
        if(trimmed.length() > 25){
            errors.add("El nombre de usuario no puede tener mas de 25 caracteres");
        }
        if (!trimmed.matches("^[a-zA-Z0-9]+$")) {
            errors.add("El nombre de usuario solo puede contener letras y números");
        }
        
        return errors;
    }
    
    public static List<String> checkIfUsernameExists(String username){
        User user = userDAO.findByUsername(username);
        if (user != null){
            errorsList.add("El nombre de usuario ya existe: " + username + ".");
        }
        return errorsList;
    }
    
    public static List<String> checkIfUsernameExists(String username, Long id){
        User user = userDAO.findByUsername(username);
        if (user != null && id != user.getId()){
            errorsList.add("El nombre de usuario ya existe: " + username + ".");
        }
        return errorsList;
    }
    
    public static List<String> validateForCreation(String username) {
        errorsList.addAll(validateUsername(username));
        if(!errorsList.isEmpty()){
            return errorsList;
        }
        errorsList.addAll(checkIfUsernameExists(username));
        return errorsList;
    }
    
    public static List<String> validateForEdit(String username, Long id){
        errorsList.addAll(validateUsername(username));
        if(!errorsList.isEmpty()){
            return errorsList;
        }
        errorsList.addAll(checkIfUsernameExists(username, id));
        return errorsList;
    }
    
}

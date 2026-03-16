package com.sonoda.odontologiawebee.util;

import com.sonoda.odontologiawebee.dto.UserDTO;
import java.util.ArrayList;
import java.util.List;

public class UserHasher {
    
    List<String> errorList = new ArrayList<>();
    public UserHasher() {
    }
    
    public List<String> validateForCreationUser(UserDTO dto){
        errorList.addAll(UsernameHasher.validateUsername(dto.getUsername()));
        errorList.addAll(EmailHasher.isValidEmail(dto.getEmail()));
        errorList.addAll(PasswordHasher.isPasswordValid(dto.getPassword(), dto.getPasswordRepeat()));
        return errorList;
    }
    
    public List<String> validateForEditUser(UserDTO dto){
        if(!dto.getPassword().isBlank() && !dto.getPasswordRepeat().isBlank()){
            errorList.addAll(PasswordHasher.isPasswordValid(dto.getPassword(), dto.getPasswordRepeat()));
        }
        errorList.addAll(UsernameHasher.validateForEdit(dto.getUsername(), dto.getId()));
        errorList.addAll(EmailHasher.isValidEmail(dto.getEmail(),dto.getId()));
        return errorList;
    }
}

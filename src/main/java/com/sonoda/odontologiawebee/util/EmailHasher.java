package com.sonoda.odontologiawebee.util;

import com.sonoda.odontologiawebee.model.entity.User;
import com.sonoda.odontologiawebee.model.service.UserService;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class EmailHasher {
    private static final UserService service = new UserService();
    private static final List<String> errors = new ArrayList<>();
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@(hotmail|gmail)\\.[A-Za-z]{2,}$";
    private static final Pattern EMAIL_PATERN = Pattern.compile(EMAIL_REGEX);

    public static List<String> isValidEmail(String email){ 
        if (email == null || email.trim().isEmpty()){
            errors.add("El correo electronico es necesario.");
            return errors;
        }
        Matcher matcher = EMAIL_PATERN.matcher(email.trim());
        if(!matcher.matches()){
            errors.add("Ingrese un email valido. Por ejemplo: ejemplo@gmail.com.");
        }
        return errors;
    }
    
    public static List<String> isValidEmail(String email, Long id){
        if(email == null || email.trim().isEmpty()){
            errors.add("El Correo Electronico es necesario.");
        }
        Matcher matcher = EMAIL_PATERN.matcher(email.trim());
        if (!matcher.matches()){
            errors.add("Ingrese un email valido. Por ejemplo: ejemplo@gmail.com");
        }
        User user = service.validateEmail(email);
        if (user == null){
            return errors;
        }
        if(email.equals(user.getEmail()) && id != user.getId()){
            errors.add("Email ya registrado para otro usuario");
        }
        return errors;
    }
}
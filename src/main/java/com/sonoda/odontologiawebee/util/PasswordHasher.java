package com.sonoda.odontologiawebee.util;

import com.password4j.Hash;
import com.password4j.HashChecker;
import com.password4j.Password;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;


public class PasswordHasher {
    
    private static final String PASSWORD_REGEX = "^(?=.*?[A-Z])(?=.*?[a-z])(?=.*?[0-9])(?=.*?[#?!@$%^&*-]).{8,}$";
    private static final Pattern PASSWORD_PATTERN = Pattern.compile(PASSWORD_REGEX);

    private static final String hasUpper = "(?=.*[A-Z])";
    private static final String hasLower = "(?=.*[a-z])";
    private static final String hasDigit = "(?=.*\\d)";
    private static final String hasSpecial = "(?=.*[#?!@$%^&*-])";
    private static final String minLength = ".{8,124}";

    private static final Pattern pUpper = Pattern.compile(hasUpper + minLength);
    private static final Pattern pLower = Pattern.compile(hasLower + minLength);
    private static final Pattern pDigit = Pattern.compile(hasDigit + minLength);
    private static final Pattern pSpecial = Pattern.compile(hasSpecial + minLength);
    
    private static final String PEPPER = ProveedorPepper.getPepper();

    public static HashResult hashForRegister(String contraseniaPlana ) {
        Hash hash = Password.hash(contraseniaPlana)
                        .addRandomSalt()
                        .addPepper(PEPPER)
                        .withPBKDF2();
        return new HashResult(hash.getResult(),hash.getSalt());
    }
    
    public static boolean validatePassword( String contraseniaPlana,
                                            String hashGuardada,
                                            String saltGuardada){
        return Password.check(contraseniaPlana,hashGuardada)
                .addSalt(saltGuardada)
                .addPepper(PEPPER)
                .withPBKDF2();
    }
        
    public static class HashResult {

        private final String result;
        private final String salt;

        public HashResult(String result, String salt) {
            this.result = result;
            this.salt = salt;
        }

        public String getResult() {
            return result;
        }

        public String getSalt() {
            return salt;
        }

    }
    
    public static List<String> isPasswordValid(String password, String repeatPassword){
        List<String> errors = new ArrayList<>();
        if(!password.equals(repeatPassword)){
            errors.add("Las contraseñas deben de ser iguales.");
            return errors;
        }        
        if(!pUpper.matcher(password).matches()){
            errors.add("Falta al menos una mayuscula (A-z)");
        }
        if(!pLower.matcher(password).matches()){
            errors.add("Falta al menos una minuscula (a-z)");
        }
        if(!pDigit.matcher(password).matches()){
            errors.add("Falta al menos un digito (0-9)");
        }
        if(!pSpecial.matcher(password).matches()){
            errors.add("Falta al menos un caracter especial (#?!@$%^&*-)");
        }
        if(password.length() < 8){
            errors.add("La contraseña debe tener al menos 8 caracteres");
        }
        return errors;
    }
    
}

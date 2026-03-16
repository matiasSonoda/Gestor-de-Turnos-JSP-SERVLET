
package com.sonoda.odontologiawebee.util;


public class ProveedorPepper {
    
    private static final String PEPPER;
    
    static{
        
        PEPPER = System.getenv("APP_PEPPER");
        if (PEPPER == null || PEPPER.isBlank()){
            throw new IllegalStateException("APP PEPPER no esta configurado en las variables de entorno");
        }    
    }
    
    public  static String getPepper(){
        return PEPPER;
    }
}
